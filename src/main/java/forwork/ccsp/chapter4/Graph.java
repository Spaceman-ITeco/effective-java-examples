package forwork.ccsp.chapter4;

import java.util.*;

public class Graph<V> {

    /** Ребро: куда ведёт и с каким весом. */
    public static final class Edge<V> {
        public final V to;
        public final double weight;

        public Edge(V to, double weight) {
            this.to = to;
            this.weight = weight;
        }

        @Override public String toString() {
            return to + "(" + weight + ")";
        }
    }

    private final boolean directed;
    // Список смежности: вершина -> список рёбер
    private final Map<V, List<Edge<V>>> adjacency = new LinkedHashMap<>();

    public Graph(boolean directed) {
        this.directed = directed;
    }

    // ---------- Вершины ----------

    /** Добавить вершину. Возвращает true, если её раньше не было. */
    public boolean addVertex(V vertex) {
        Objects.requireNonNull(vertex, "vertex");
        if (adjacency.containsKey(vertex)) return false;
        adjacency.put(vertex, new ArrayList<>());
        return true;
    }

    /**
     * Удалить вершину и все инцидентные ей рёбра.
     * Возвращает true, если вершина существовала.
     */
    public boolean removeVertex(V vertex) {
        if (vertex == null || !adjacency.containsKey(vertex)) return false;

        adjacency.remove(vertex);

        // Убираем все рёбра, ведущие в удалённую вершину
        for (List<Edge<V>> edges : adjacency.values()) {
            edges.removeIf(e -> e.to.equals(vertex));
        }
        return true;
    }

    public boolean containsVertex(V vertex) {
        return adjacency.containsKey(vertex);
    }

    public Set<V> vertices() {
        return Collections.unmodifiableSet(adjacency.keySet());
    }

    public int vertexCount() {
        return adjacency.size();
    }

    // ---------- Рёбра ----------

    /** Добавить ребро с весом по умолчанию 1. */
    public void addEdge(V from, V to) {
        addEdge(from, to, 1.0);
    }

    public void addEdge(V from, V to, double weight) {
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        addVertex(from);
        addVertex(to);

        adjacency.get(from).add(new Edge<>(to, weight));
        if (!directed && !from.equals(to)) {
            adjacency.get(to).add(new Edge<>(from, weight));
        }
    }

    /**
     * Удалить ребро from -> to. Если граф неориентированный — удалит и обратное.
     * Возвращает true, если хотя бы одно ребро было удалено.
     */
    public boolean removeEdge(V from, V to) {
        if (from == null || to == null) return false;
        List<Edge<V>> fromEdges = adjacency.get(from);
        if (fromEdges == null) return false;

        boolean removed = fromEdges.removeIf(e -> e.to.equals(to));
        if (removed && !directed && !from.equals(to)) {
            List<Edge<V>> toEdges = adjacency.get(to);
            if (toEdges != null) {
                toEdges.removeIf(e -> e.to.equals(from));
            }
        }
        return removed;
    }

    public boolean hasEdge(V from, V to) {
        List<Edge<V>> edges = adjacency.get(from);
        if (edges == null) return false;
        for (Edge<V> e : edges) if (e.to.equals(to)) return true;
        return false;
    }

    public int edgeCount() {
        int total = 0;
        for (List<Edge<V>> edges : adjacency.values()) total += edges.size();
        return directed ? total : total / 2;
    }

    public List<Edge<V>> neighbors(V vertex) {
        List<Edge<V>> edges = adjacency.get(vertex);
        return edges == null ? List.of() : Collections.unmodifiableList(edges);
    }

    // ---------- Обходы ----------

    public List<V> bfs(V start) {
        if (!adjacency.containsKey(start)) return List.of();

        List<V> order = new ArrayList<>();
        Set<V> visited = new HashSet<>();
        Deque<V> queue = new ArrayDeque<>();

        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            V v = queue.poll();
            order.add(v);
            for (Edge<V> e : adjacency.get(v)) {
                if (visited.add(e.to)) queue.offer(e.to);
            }
        }
        return order;
    }

    public List<V> dfs(V start) {
        if (!adjacency.containsKey(start)) return List.of();

        List<V> order = new ArrayList<>();
        Set<V> visited = new HashSet<>();
        Deque<V> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            V v = stack.pop();
            if (!visited.add(v)) continue;
            order.add(v);
            // Кладём в обратном порядке, чтобы обход шёл «слева направо»
            List<Edge<V>> edges = adjacency.get(v);
            for (int i = edges.size() - 1; i >= 0; i--) {
                V next = edges.get(i).to;
                if (!visited.contains(next)) stack.push(next);
            }
        }
        return order;
    }

    // ---------- Печать ----------

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(directed ? "Directed" : "Undirected")
                .append(" graph, vertices=").append(vertexCount())
                .append(", edges=").append(edgeCount()).append('\n');
        for (Map.Entry<V, List<Edge<V>>> e : adjacency.entrySet()) {
            sb.append("  ").append(e.getKey()).append(" -> ").append(e.getValue()).append('\n');
        }
        return sb.toString();
    }

    // ---------- Демонстрация ----------

    public static void main(String[] args) {
        Graph<String> g = new Graph<>(false);

        // Добавляем вершины
        g.addVertex("A");
        g.addVertex("B");
        g.addVertex("C");
        g.addVertex("D");

        // Добавляем рёбра (неориентированные)
        g.addEdge("A", "B", 1);
        g.addEdge("A", "C", 2);
        g.addEdge("B", "C", 3);
        g.addEdge("C", "D", 4);
        g.addEdge("B", "D", 5);

        System.out.println("Исходный граф:");
        System.out.println(g);

        System.out.println("BFS от A: " + g.bfs("A"));
        System.out.println("DFS от A: " + g.dfs("A"));
        System.out.println();

        // Удаляем ребро
        System.out.println("Удаляем ребро B-D: " + g.removeEdge("B", "D"));
        System.out.println(g);

        // Удаляем вершину (все её рёбра уходят автоматически)
        System.out.println("Удаляем вершину C: " + g.removeVertex("C"));
        System.out.println(g);

        System.out.println("BFS от A: " + g.bfs("A"));
        System.out.println("Содержит C? " + g.containsVertex("C"));
        System.out.println("Ребро A-C существует? " + g.hasEdge("A", "C"));
        System.out.println("Число вершин: " + g.vertexCount());
        System.out.println("Число рёбер:   " + g.edgeCount());

        // Популярные «ошибочные» вызовы — не падают, а возвращают false
        System.out.println("Повторное удаление C: " + g.removeVertex("C"));
        System.out.println("Удаление несуществующего ребра: " + g.removeEdge("A", "Z"));
    }
}
