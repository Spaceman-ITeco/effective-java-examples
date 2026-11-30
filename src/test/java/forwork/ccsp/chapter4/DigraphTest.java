package forwork.ccsp.chapter4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DigraphTest {

    @Test
    void directedAddEdgeIsAsymmetric() {
        GraphDirect<String> g = GraphDirect.directed();
        g.addEdge("A", "B");
        assertTrue(g.hasEdge("A", "B"));
        assertFalse(g.hasEdge("B", "A"));
    }

    @Test
    void removeEdgeRemovesOnlyOneDirection() {
        GraphDirect<String> g = GraphDirect.directed();
        g.addEdge("A", "B");
        g.addEdge("B", "A");
        assertTrue(g.removeEdge("A", "B"));
        assertFalse(g.hasEdge("A", "B"));
        assertTrue(g.hasEdge("B", "A"));
    }

    @Test
    void inAndOutDegreeDiffer() {
        GraphDirect<String> g = GraphDirect.directed();
        g.addEdge("A", "B");
        g.addEdge("A", "C");
        g.addEdge("B", "A");

        assertEquals(2, g.outDegree("A"));
        assertEquals(1, g.inDegree("A"));
        assertEquals(1, g.outDegree("B"));
        assertEquals(1, g.inDegree("B"));
    }

    @Test
    void removeVertexCleansBothDirections() {
        GraphDirect<String> g = GraphDirect.directed();
        g.addEdge("A", "B");
        g.addEdge("B", "C");
        g.addEdge("C", "B");

        g.removeVertex("B");
        assertFalse(g.containsVertex("B"));
        assertFalse(g.hasEdge("A", "B"));
        assertFalse(g.hasEdge("C", "B"));
        assertFalse(g.hasEdge("B", "C"));
        assertEquals(0, g.edgeCount());
    }

    @Test
    void topologicalSortOnDag() {
        GraphDirect<String> g = GraphDirect.directed();
        g.addEdge("A", "B");
        g.addEdge("A", "C");
        g.addEdge("B", "D");
        g.addEdge("C", "D");

        var order = g.topologicalSort().orElseThrow();
        assertTrue(order.indexOf("A") < order.indexOf("B"));
        assertTrue(order.indexOf("A") < order.indexOf("C"));
        assertTrue(order.indexOf("B") < order.indexOf("D"));
        assertTrue(order.indexOf("C") < order.indexOf("D"));
    }

    @Test
    void cycleDetection() {
        GraphDirect<String> g = GraphDirect.directed();
        g.addEdge("A", "B");
        g.addEdge("B", "C");
        g.addEdge("C", "A");
        assertTrue(g.hasCycle());
    }

    @Test
    void topoThrowsForUndirected() {
        GraphDirect<String> g = GraphDirect.undirected();
        assertThrows(IllegalStateException.class, g::topologicalSort);
    }
}
