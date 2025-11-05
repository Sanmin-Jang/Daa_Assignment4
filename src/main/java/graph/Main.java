package graph;
import graph.model.*;
import graph.scc.KosarajuSCC;
import graph.topo.KahnsAlgorithm;
import graph.dagsp.DAGShortestPath;
import graph.dagsp.CriticalPath;
import graph.generator.GraphJsonParser;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Smart City Scheduling Analysis ===\n");

        // Test with all generated datasets
        testWithDataset("small_dag_8_10.json");
        testWithDataset("small_cycle_7_9.json");
        testWithDataset("small_two_cycles_9_12.json");
        testWithDataset("medium_mixed_15_18.json");
        testWithDataset("medium_dense_dag_12_25.json");
        testWithDataset("medium_sparse_18_20.json");
        testWithDataset("large_complex_35_45.json");
        testWithDataset("large_almost_dag_28_35.json");
        testWithDataset("large_multiple_scc_45_60.json");
        testWithDataset("task_converted.json");
    }

    private static void testWithDataset(String filename) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("DATASET ANALYSIS: " + filename);
        System.out.println("=".repeat(50));

        try {
            Graph graph = GraphJsonParser.parseGraphFromFile(filename);

            // 1. SCC Analysis
            System.out.println("\n1. STRONGLY CONNECTED COMPONENTS (SCC) ANALYSIS");
            KosarajuSCC sccFinder = new KosarajuSCC();
            List<List<Vertex>> sccs = sccFinder.findSCCs(graph);

            System.out.println("Found SCCs: " + sccs.size());
            for (int i = 0; i < sccs.size(); i++) {
                System.out.println("  SCC " + i + ": " + sccs.get(i) + " (size: " + sccs.get(i).size() + ")");
            }

            // Build condensation graph
            Graph condensation = sccFinder.buildCondensationGraph(graph, sccs);
            System.out.println("Condensation graph: " + condensation.getVertices().size() + " vertices");

            // 2. Topological Sort (if DAG)
            System.out.println("\n2. TOPOLOGICAL SORT");
            KahnsAlgorithm topologicalSort = new KahnsAlgorithm();
            List<Vertex> topoOrder = topologicalSort.topologicalSort(condensation);
            System.out.println("Topological order: " + topoOrder);

            // 3. Critical Path Analysis on CONDENSATION GRAPH
            System.out.println("\n3. CRITICAL PATH ANALYSIS");
            CriticalPath criticalPath = new CriticalPath();
            CriticalPath.CriticalPathResult result = criticalPath.findCriticalPath(condensation, sccs);
            System.out.println("Critical path length: " + result.getLength());
            System.out.println("Critical path (component representatives): " + result.getPath());

            // 4. Shortest Paths in DAG (optional - on condensation graph)
            System.out.println("\n4. SHORTEST PATHS IN DAG");
            if (!condensation.getVertices().isEmpty()) {
                DAGShortestPath shortestPath = new DAGShortestPath();
                Vertex source = condensation.getVertices().get(0);
                Map<Vertex, Integer> distances = shortestPath.shortestPath(condensation, source);
                System.out.println("Shortest distances from " + source + ":");
                for (Map.Entry<Vertex, Integer> entry : distances.entrySet()) {
                    System.out.println("  to " + entry.getKey() + ": " +
                            (entry.getValue() == Integer.MAX_VALUE ? "∞" : entry.getValue()));
                }
            }

        } catch (Exception e) {
            System.out.println("❌ Error analyzing " + filename + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
}