package graph.dagsp;

import graph.model.*;
import graph.topo.KahnsAlgorithm;
import metrics.Metrics;
import java.util.*;

public class DAGShortestPath {
    private Metrics metrics;

    public DAGShortestPath() {
        this.metrics = new Metrics("DAG Shortest Path");
    }

    public Map<Vertex, Integer> shortestPath(Graph graph, Vertex source) {
        metrics.start();

        KahnsAlgorithm topologicalSort = new KahnsAlgorithm();
        List<Vertex> topoOrder = topologicalSort.topologicalSort(graph);

        Map<Vertex, Integer> distance = new HashMap<>();

        // Initialize distances
        for (Vertex vertex : graph.getVertices()) {
            distance.put(vertex, Integer.MAX_VALUE);
        }
        distance.put(source, 0);

        // Process vertices in topological order
        for (Vertex vertex : topoOrder) {
            metrics.incrementOperation();

            if (distance.get(vertex) != Integer.MAX_VALUE) {
                for (Edge edge : graph.getEdges(vertex)) {
                    metrics.incrementOperation();

                    int newDist = distance.get(vertex) + edge.getWeight();
                    if (newDist < distance.get(edge.getTo())) {
                        distance.put(edge.getTo(), newDist);
                    }
                }
            }
        }

        metrics.printMetrics();
        return distance;
    }

    /**
     * Find a source vertex (with in-degree 0) for better shortest path results
     */
    public Vertex findSourceVertex(Graph graph) {
        Map<Vertex, Integer> inDegree = new HashMap<>();

        for (Vertex vertex : graph.getVertices()) {
            inDegree.put(vertex, 0);
        }

        for (Vertex vertex : graph.getVertices()) {
            for (Edge edge : graph.getEdges(vertex)) {
                inDegree.put(edge.getTo(), inDegree.get(edge.getTo()) + 1);
            }
        }

        for (Vertex vertex : graph.getVertices()) {
            if (inDegree.get(vertex) == 0) {
                return vertex;
            }
        }

        // If no vertex with in-degree 0, return the first vertex
        return graph.getVertices().get(0);
    }
}