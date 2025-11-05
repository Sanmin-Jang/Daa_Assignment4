package graph.topo;

import graph.model.*;
import metrics.Metrics;
import java.util.*;

public class KahnsAlgorithm {
    private Metrics metrics;

    public KahnsAlgorithm() {
        this.metrics = new Metrics("Kahn's Topological Sort");
    }

    public List<Vertex> topologicalSort(Graph graph) {
        metrics.start();

        Map<Vertex, Integer> inDegree = new HashMap<>();
        Queue<Vertex> queue = new LinkedList<>();
        List<Vertex> result = new ArrayList<>();

        // Initialize in-degree
        for (Vertex vertex : graph.getVertices()) {
            inDegree.put(vertex, 0);
        }

        // Calculate in-degree
        for (Vertex vertex : graph.getVertices()) {
            for (Edge edge : graph.getEdges(vertex)) {
                inDegree.put(edge.getTo(), inDegree.get(edge.getTo()) + 1);
                metrics.incrementOperation();
            }
        }

        // Add vertices with 0 in-degree to queue
        for (Vertex vertex : graph.getVertices()) {
            if (inDegree.get(vertex) == 0) {
                queue.add(vertex);
            }
            metrics.incrementOperation();
        }

        // Process queue
        while (!queue.isEmpty()) {
            Vertex current = queue.poll();
            result.add(current);
            metrics.incrementOperation();

            for (Edge edge : graph.getEdges(current)) {
                Vertex neighbor = edge.getTo();
                inDegree.put(neighbor, inDegree.get(neighbor) - 1);

                if (inDegree.get(neighbor) == 0) {
                    queue.add(neighbor);
                }
                metrics.incrementOperation();
            }
        }

        // Check for cycles
        if (result.size() != graph.getVertices().size()) {
            throw new IllegalArgumentException("Graph has cycles, cannot perform topological sort");
        }

        metrics.printMetrics();
        return result;
    }
}