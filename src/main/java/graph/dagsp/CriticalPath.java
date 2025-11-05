package graph.dagsp;

import graph.model.*;
import graph.topo.KahnsAlgorithm;
import metrics.Metrics;
import java.util.*;

public class CriticalPath {
    private Metrics metrics;

    public CriticalPath() {
        this.metrics = new Metrics("Critical Path (Longest Path)");
    }

    /**
     * Find critical path in the condensation graph (DAG of SCCs)
     */
    public CriticalPathResult findCriticalPath(Graph condensationGraph, List<List<Vertex>> sccs) {
        metrics.start();

        KahnsAlgorithm topologicalSort = new KahnsAlgorithm();
        List<Vertex> topoOrder = topologicalSort.topologicalSort(condensationGraph);

        Map<Vertex, Integer> dist = new HashMap<>();
        Map<Vertex, Vertex> predecessor = new HashMap<>();

        // Initialize distances to negative infinity (for longest path)
        for (Vertex component : condensationGraph.getVertices()) {
            dist.put(component, Integer.MIN_VALUE);
            predecessor.put(component, null);
        }

        // Start from components with in-degree 0
        for (Vertex component : topoOrder) {
            if (getInDegree(condensationGraph, component) == 0) {
                dist.put(component, getComponentDuration(component, sccs));
            }
        }

        // Calculate longest paths
        for (Vertex component : topoOrder) {
            metrics.incrementOperation();
            int currentDist = dist.get(component);

            if (currentDist != Integer.MIN_VALUE) {
                for (Edge edge : condensationGraph.getEdges(component)) {
                    metrics.incrementOperation();
                    Vertex neighbor = edge.getTo();
                    int newDist = currentDist + edge.getWeight() + getComponentDuration(neighbor, sccs);

                    if (newDist > dist.get(neighbor)) {
                        dist.put(neighbor, newDist);
                        predecessor.put(neighbor, component);
                    }
                }
            }
        }

        // Find component with maximum distance
        Vertex endComponent = null;
        int maxDist = Integer.MIN_VALUE;
        for (Map.Entry<Vertex, Integer> entry : dist.entrySet()) {
            if (entry.getValue() > maxDist) {
                maxDist = entry.getValue();
                endComponent = entry.getKey();
            }
            metrics.incrementOperation();
        }

        // Reconstruct critical path
        List<Vertex> criticalPathComponents = reconstructPath(predecessor, endComponent);
        List<Vertex> criticalPath = convertToOriginalVertices(criticalPathComponents, sccs);

        metrics.printMetrics();
        return new CriticalPathResult(criticalPath, maxDist);
    }

    private int getInDegree(Graph graph, Vertex vertex) {
        int inDegree = 0;
        for (Vertex v : graph.getVertices()) {
            for (Edge edge : graph.getEdges(v)) {
                if (edge.getTo().equals(vertex)) {
                    inDegree++;
                }
            }
        }
        return inDegree;
    }

    private int getComponentDuration(Vertex component, List<List<Vertex>> sccs) {
        int componentIndex = getComponentIndex(component);
        if (componentIndex >= 0 && componentIndex < sccs.size()) {
            int maxDuration = 0;
            for (Vertex vertex : sccs.get(componentIndex)) {
                maxDuration = Math.max(maxDuration, vertex.getDuration());
            }
            return maxDuration;
        }
        return 0;
    }

    private int getComponentIndex(Vertex component) {
        try {
            return Integer.parseInt(component.getId().substring(1));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private List<Vertex> reconstructPath(Map<Vertex, Vertex> predecessor, Vertex endVertex) {
        List<Vertex> path = new ArrayList<>();
        Vertex current = endVertex;

        while (current != null) {
            path.add(0, current);
            current = predecessor.get(current);
        }

        return path;
    }

    private List<Vertex> convertToOriginalVertices(List<Vertex> componentPath, List<List<Vertex>> sccs) {
        List<Vertex> originalPath = new ArrayList<>();

        for (Vertex component : componentPath) {
            int componentIndex = getComponentIndex(component);
            if (componentIndex >= 0 && componentIndex < sccs.size() && !sccs.get(componentIndex).isEmpty()) {
                // Take the vertex with maximum duration from the SCC
                Vertex maxDurationVertex = sccs.get(componentIndex).get(0);
                for (Vertex vertex : sccs.get(componentIndex)) {
                    if (vertex.getDuration() > maxDurationVertex.getDuration()) {
                        maxDurationVertex = vertex;
                    }
                }
                originalPath.add(maxDurationVertex);
            }
        }

        return originalPath;
    }

    public static class CriticalPathResult {
        private List<Vertex> path;
        private int length;

        public CriticalPathResult(List<Vertex> path, int length) {
            this.path = path;
            this.length = length;
        }

        public List<Vertex> getPath() { return path; }
        public int getLength() { return length; }
    }
}