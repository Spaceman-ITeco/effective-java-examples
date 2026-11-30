package forwork.ccsp.chapter4;

public class DigraphDemo {

    public static void main(String[] args) {
        // Вариант 1: фабрика
        GraphDirect<String> g = GraphDirect.directed();
        g.addEdge("A", "B");
        g.addEdge("A", "C");
        g.addEdge("B", "D");
        g.addEdge("C", "D");
        g.addEdge("D", "E");

        System.out.println("=== Ориентированный граф ===");
        System.out.println(g);

        System.out.println("successors(A)   = " + g.successors("A"));
        System.out.println("predecessors(D) = " + g.predecessors("D"));
        System.out.println("outDegree(A)=" + g.outDegree("A")
                + ", inDegree(A)=" + g.inDegree("A"));
        System.out.println("BFS от A: " + g.bfs("A"));
        System.out.println("DFS от A: " + g.dfs("A"));

        // Удаляем дугу — в ориентированном графе пропадёт только одна
        System.out.println("\nУдаляем A -> B");
        g.removeEdge("A", "B");
        System.out.println("hasEdge(A, B)=" + g.hasEdge("A", "B")
                + ", hasEdge(B, A)=" + g.hasEdge("B", "A"));

        // Удаление вершины уносит все её дуги в обе стороны
        System.out.println("\nУдаляем D");
        g.removeVertex("D");
        System.out.println(g);

        // Топологическая сортировка на чистом DAG
        System.out.println("=== Топологическая сортировка ===");
        GraphDirect<String> dag = GraphDirect.directed();
        dag.addEdge("shirt", "tie");
        dag.addEdge("tie", "jacket");
        dag.addEdge("pants", "shoes");
        dag.addEdge("socks", "shoes");
        dag.addEdge("underwear", "pants");
        dag.addEdge("pants", "belt");
        dag.addEdge("belt", "jacket");
        dag.addEdge("shirt", "belt");

        System.out.println("DAG hasCycle? " + dag.hasCycle());
        System.out.println("topo order: " + dag.topologicalSort().orElseThrow());

        // Цикл
        dag.addEdge("jacket", "shirt");
        System.out.println("После добавления jacket->shirt: hasCycle? " + dag.hasCycle());

        // Digraph-обёртка
        System.out.println("\n=== Digraph ===");
        Digraph<String> dg = new Digraph<>();
        dg.addArc("X", "Y", 2.5);
        dg.addArc("Y", "Z");
        dg.addArc("W", "Y");
        System.out.println("sources: " + dg.sources());
        System.out.println("sinks:   " + dg.sinks());
        System.out.println("incoming(Y): " + dg.incoming("Y"));
        System.out.println("outgoing(Y): " + dg.outgoing("Y"));
    }
}
