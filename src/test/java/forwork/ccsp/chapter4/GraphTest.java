package forwork.ccsp.chapter4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GraphTest {

    @Test
    void addAndRemoveVertexRemovesIncidentEdges() {
        Graph<String> g = new Graph<>(false);
        g.addEdge("A", "B");
        g.addEdge("B", "C");

        assertTrue(g.removeVertex("B"));
        assertFalse(g.containsVertex("B"));
        assertFalse(g.hasEdge("A", "B"));
        assertFalse(g.hasEdge("C", "B"));
        assertEquals(0, g.edgeCount());
        assertEquals(2, g.vertexCount());
    }

    @Test
    void removeEdgeUndirectedClearsBothSides() {
        Graph<String> g = new Graph<>(false);
        g.addEdge("A", "B");

        assertTrue(g.removeEdge("A", "B"));
        assertFalse(g.hasEdge("A", "B"));
        assertFalse(g.hasEdge("B", "A"));
        assertEquals(0, g.edgeCount());
    }

    @Test
    void removeEdgeDirectedClearsOnlyOneSide() {
        Graph<String> g = new Graph<>(true);
        g.addEdge("A", "B");
        g.addEdge("B", "A");

        assertTrue(g.removeEdge("A", "B"));
        assertFalse(g.hasEdge("A", "B"));
        assertTrue(g.hasEdge("B", "A"));
    }

    @Test
    void removingMissingThingsReturnsFalse() {
        Graph<String> g = new Graph<>(false);
        assertFalse(g.removeVertex("X"));
        assertFalse(g.removeEdge("X", "Y"));
    }

    @Test
    void bfsAfterRemovalSeesActualGraph() {
        Graph<String> g = new Graph<>(false);
        g.addEdge("A", "B");
        g.addEdge("A", "C");
        g.addEdge("B", "D");

        g.removeVertex("C");
        assertEquals(java.util.List.of("A", "B", "D"), g.bfs("A"));
    }
}
