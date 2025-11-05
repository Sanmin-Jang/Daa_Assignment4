package graph;

import graph.model.*;
import graph.scc.KosarajuSCC;
import graph.topo.KahnsAlgorithm;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class GraphAlgorithmsTest {

    @Test
    public void testSCC() {
        Graph graph = new Graph();
        Vertex A = new Vertex("A", 1);
        Vertex B = new Vertex("B", 1);
        Vertex C = new Vertex("C", 1);

        graph.addVertex(A);
        graph.addVertex(B);
        graph.addVertex(C);

        graph.addEdge(A, B, 1);
        graph.addEdge(B, C, 1);
        graph.addEdge(C, A, 1); // Creates a cycle

        KosarajuSCC scc = new KosarajuSCC();
        List<List<Vertex>> sccs = scc.findSCCs(graph);

        assertEquals(1, sccs.size()); // All vertices in one SCC
        assertEquals(3, sccs.get(0).size());
    }

    @Test
    public void testTopologicalSort() {
        Graph graph = new Graph();
        Vertex A = new Vertex("A", 1);
        Vertex B = new Vertex("B", 1);
        Vertex C = new Vertex("C", 1);

        graph.addVertex(A);
        graph.addVertex(B);
        graph.addVertex(C);

        graph.addEdge(A, B, 1);
        graph.addEdge(B, C, 1);

        KahnsAlgorithm topo = new KahnsAlgorithm();
        List<Vertex> result = topo.topologicalSort(graph);

        assertEquals(3, result.size());
        assertEquals(A, result.get(0));
        assertEquals(B, result.get(1));
        assertEquals(C, result.get(2));
    }
}