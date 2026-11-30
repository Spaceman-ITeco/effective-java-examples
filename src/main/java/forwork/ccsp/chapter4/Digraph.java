package forwork.ccsp.chapter4;

import java.util.ArrayList;
import java.util.List;

public class Digraph<V> extends GraphDirect<V> {

    public Digraph() {
        super(true);
    }

    /** Удобный псевдоним для читаемости кода. */
    public void addArc(V from, V to) {
        addEdge(from, to, 1.0);
    }

    public void addArc(V from, V to, double weight) {
        addEdge(from, to, weight);
    }

    public boolean removeArc(V from, V to) {
        return removeEdge(from, to);
    }

    public List<Edge<V>> outgoing(V v) {
        return successors(v);
    }

    public List<Edge<V>> incoming(V v) {
        return predecessors(v);
    }

    /** Все вершины-источники (in-degree = 0). */
    public List<V> sources() {
        List<V> result = new ArrayList<>();
        for (V v : vertices()) if (inDegree(v) == 0) result.add(v);
        return result;
    }

    /** Все вершины-стоки (out-degree = 0). */
    public List<V> sinks() {
        List<V> result = new ArrayList<>();
        for (V v : vertices()) if (outDegree(v) == 0) result.add(v);
        return result;
    }
}
