package forwork.ccsp.chapter4;

import java.util.*;

public class GraphDirect<V> {

    public static final class Edge<V> {
        public final V to;
        public final double weight;
        public Edge(V to, double weight) { this.to = to; this.weight = weight; }
        @Override public String toString() { return to + "(" + weight + ")"; }
    }

    private final boolean directed;
    private final Map<V, List<Edge<V>>> out = new LinkedHashMap<>(); // исходящие
    private final Map<V, List<Edge<V>>> in  = new LinkedHashMap<>(); // входящие (только для directed)

    protected GraphDirect(boolean directed) {
        this.directed = directed;
    }

    /** Явная фабрика для ориентированного графа. */
    public static <V> GraphDirect<V> directed() {
        return new GraphDirect<>(true);
    }

    /** Явная фабрика для неориентированного графа. */
    public static <V> GraphDirect<V> undirected() {
        return new GraphDirect<>(false);
    }

    public boolean isDirected() {
        return directed;
    }

    // ---------- Вершины ----------

    public boolean addVertex(V vertex) {
        Objects.requireNonNull(vertex, "vertex");
        if (out.containsKey(vertex)) return false;
        out.put(vertex, new ArrayList<>());
        if (directed) in.put(vertex, new ArrayList<>());
        return true;
    }

    public boolean removeVertex(V vertex) {
        if (vertex == null || !out.containsKey(vertex)) return false;

        out.remove(vertex);
        if (directed) in.remove(vertex);

        // Убираем исходящие к удалённой вершине
        for (List<Edge<V>> edges : out.values()) {
            edges.removeIf(e -> e.to.equals(vertex));
        }
        // Убираем входящие из удалённой вершины
        if (directed) {
            for (List<Edge<V>> edges : in.values()) {
                edges.removeIf(e -> e.to.equals(vertex));
            }
        }
        return true;
    }

    public boolean containsVertex(V v)    { return out.containsKey(v); }
    public Set<V> vertices()              { return Collections.unmodifiableSet(out.keySet()); }
    public int vertexCount()              { return out.size(); }

    // ---------- Дуги / рёбра ----------

    public void addEdge(V from, V to)              { addEdge(from, to, 1.0); }

    public void addEdge(V from, V to, double w) {
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        addVertex(from);
        addVertex(to);

        out.get(from).add(new Edge<>(to, w));

        if (directed) {
            in.get(to).add(new Edge<>(from, w));
        } else if (!from.equals(to)) {
            out.get(to).add(new Edge<>(from, w));
        }
    }

    /**
     * Удаление дуги from -> to.
     * В ориентированном графе удаляется строго одна дуга,
     * в неориентированном — вместе с обратной.
     */
    public boolean removeEdge(V from, V to) {
        if (from == null || to == null) return false;
        List<Edge<V>> fromEdges = out.get(from);
        if (fromEdges == null) return false;

        boolean removed = fromEdges.removeIf(e -> e.to.equals(to));
        if (!removed) return false;

        if (directed) {
            List<Edge<V>> toIn = in.get(to);
            if (toIn != null) toIn.removeIf(e -> e.to.equals(from));
        } else if (!from.equals(to)) {
            List<Edge<V>> toEdges = out.get(to);
            if (toEdges != null) toEdges.removeIf(e -> e.to.equals(from));
        }
        return true;
    }

    /** Проверка наличия дуги from -> to. */
    public boolean hasEdge(V from, V to) {
        List<Edge<V>> edges = out.get(from);
        if (edges == null) return false;
        for (Edge<V> e : edges) if (e.to.equals(to)) return true;
        return false;
    }

    public int edgeCount() {
        int total = 0;
        for (List<Edge<V>> edges : out.values()) total += edges.size();
        return directed ? total : total / 2;
    }

    // ---------- Соседи: направленные vs ненаправленные ----------

    /** Исходящие соседи вершины (для неориентированного — просто соседи). */
    public List<Edge<V>> successors(V v) {
        List<Edge<V>> edges = out.get(v);
        return edges == null ? List.of() : Collections.unmodifiableList(edges);
    }

    /** Входящие соседи. В неориентированном графе = successors(). */
    public List<Edge<V>> predecessors(V v) {
        if (!directed) return successors(v);
        List<Edge<V>> edges = in.get(v);
        return edges == null ? List.of() : Collections.unmodifiableList(edges);
    }

    /** Универсальный neighbors(): для ориентированного = successors. */
    public List<Edge<V>> neighbors(V v) {
        return successors(v);
    }

    /** Полустепень исхода. */
    public int outDegree(V v) {
        List<Edge<V>> edges = out.get(v);
        return edges == null ? 0 : edges.size();
    }

    /** Полустепень захода. В неориентированном графе = outDegree(). */
    public int inDegree(V v) {
        if (!directed) return outDegree(v);
        List<Edge<V>> edges = in.get(v);
        return edges == null ? 0 : edges.size();
    }

    // ---------- Обходы ----------

    /** BFS по исходящим дугам. */
    public List<V> bfs(V start) {
        if (!out.containsKey(start)) return List.of();
        List<V> order = new ArrayList<>();
        Set<V> visited = new HashSet<>();
        Deque<V> q = new ArrayDeque<>();
        q.offer(start); visited.add(start);
        while (!q.isEmpty()) {
            V v = q.poll();
            order.add(v);
            for (Edge<V> e : out.get(v)) {
                if (visited.add(e.to)) q.offer(e.to);
            }
        }
        return order;
    }

    /** DFS по исходящим дугам. */
    public List<V> dfs(V start) {
        if (!out.containsKey(start)) return List.of();
        List<V> order = new ArrayList<>();
        Set<V> visited = new HashSet<>();
        Deque<V> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            V v = stack.pop();
            if (!visited.add(v)) continue;
            order.add(v);
            List<Edge<V>> edges = out.get(v);
            for (int i = edges.size() - 1; i >= 0; i--) {
                V next = edges.get(i).to;
                if (!visited.contains(next)) stack.push(next);
            }
        }
        return order;
    }

    // ---------- Только для ориентированного графа ----------

    /** Топологическая сортировка (алгоритм Кана). Только для DAG. */
    public Optional<List<V>> topologicalSort() {
        if (!directed) throw new IllegalStateException("Только для ориентированного графа");

        Map<V, Integer> indeg = new LinkedHashMap<>();
        for (V v : out.keySet()) indeg.put(v, 0);
        for (V v : out.keySet()) {
            for (Edge<V> e : out.get(v)) {
                indeg.merge(e.to, 1, Integer::sum);
            }
        }

        Deque<V> queue = new ArrayDeque<>();
        for (Map.Entry<V, Integer> e : indeg.entrySet()) {
            if (e.getValue() == 0) queue.offer(e.getKey());
        }

        List<V> order = new ArrayList<>(out.size());
        while (!queue.isEmpty()) {
            V v = queue.poll();
            order.add(v);
            for (Edge<V> e : out.get(v)) {
                int d = indeg.merge(e.to, -1, Integer::sum);
                if (d == 0) queue.offer(e.to);
            }
        }

        return order.size() == out.size() ? Optional.of(order) : Optional.empty();
    }

    /** Есть ли цикл (только для ориентированного графа). */
    public boolean hasCycle() {
        if (!directed) throw new IllegalStateException("Только для ориентированного графа");
        return topologicalSort().isEmpty();
    }

    // ---------- Печать ----------

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(directed ? "Digraph" : "Graph")
                .append(" vertices=").append(vertexCount())
                .append(" edges=").append(edgeCount()).append('\n');
        for (Map.Entry<V, List<Edge<V>>> e : out.entrySet()) {
            sb.append("  ").append(e.getKey()).append(" -> ").append(e.getValue()).append('\n');
        }
        if (directed) {
            sb.append("  --- входящие ---\n");
            for (Map.Entry<V, List<Edge<V>>> e : in.entrySet()) {
                sb.append("  ").append(e.getKey()).append(" <- ").append(e.getValue()).append('\n');
            }
        }
        return sb.toString();
    }
}
