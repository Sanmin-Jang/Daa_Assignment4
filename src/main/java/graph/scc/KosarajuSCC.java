package graph.scc;

import graph.model.*;
import metrics.Metrics;
import java.util.*;

public class KosarajuSCC {
    private Metrics metrics;

    public KosarajuSCC() {
        this.metrics = new Metrics("Kosaraju SCC");
    }

    public List<List<Vertex>> findSCCs(Graph graph) {
        metrics.start();

        Stack<Vertex> stack = new Stack<>();
        Set<Vertex> visited = new HashSet<>();
        List<List<Vertex>> sccs = new ArrayList<>();

        // First DFS to fill the stack
        for (Vertex vertex : graph.getVertices()) {
            if (!visited.contains(vertex)) {
                dfsFirstPass(graph, vertex, visited, stack);
            }
        }

        // Get transpose graph
        Graph transpose = graph.getTranspose();
        visited.clear();

        // Second DFS on transpose graph in stack order
        while (!stack.isEmpty()) {
            Vertex vertex = stack.pop();
            if (!visited.contains(vertex)) {
                List<Vertex> scc = new ArrayList<>();
                dfsSecondPass(transpose, vertex, visited, scc);
                sccs.add(scc);
            }
        }

        metrics.printMetrics();
        return sccs;
    }

    private void dfsFirstPass(Graph graph, Vertex vertex, Set<Vertex> visited, Stack<Vertex> stack) {
        visited.add(vertex);
        metrics.incrementOperation();

        for (Edge edge : graph.getEdges(vertex)) {
            Vertex neighbor = edge.getTo();
            if (!visited.contains(neighbor)) {
                dfsFirstPass(graph, neighbor, visited, stack);
            }
            metrics.incrementOperation();
        }

        stack.push(vertex);
    }

    private void dfsSecondPass(Graph graph, Vertex vertex, Set<Vertex> visited, List<Vertex> scc) {
        visited.add(vertex);
        scc.add(vertex);
        metrics.incrementOperation();

        for (Edge edge : graph.getEdges(vertex)) {
            Vertex neighbor = edge.getTo();
            if (!visited.contains(neighbor)) {
                dfsSecondPass(graph, neighbor, visited, scc);
            }
            metrics.incrementOperation();
        }
    }

    public Graph buildCondensationGraph(Graph originalGraph, List<List<Vertex>> sccs) {
        Map<Vertex, Integer> vertexToComponent = new HashMap<>();
        Graph condensation = new Graph();

        // Map each vertex to its component
        for (int i = 0; i < sccs.size(); i++) {
            for (Vertex vertex : sccs.get(i)) {
                vertexToComponent.put(vertex, i);
            }
        }

        for (int i = 0; i < sccs.size(); i++) {
            condensation.addVertex(new Vertex("C" + i, 0));
        }

        // Add edges between components
        Set<String> addedEdges = new HashSet<>();
        for (Vertex vertex : originalGraph.getVertices()) {
            int fromComponent = vertexToComponent.get(vertex);

            for (Edge edge : originalGraph.getEdges(vertex)) {
                int toComponent = vertexToComponent.get(edge.getTo());

                if (fromComponent != toComponent) {
                    String edgeKey = fromComponent + "->" + toComponent;
                    if (!addedEdges.contains(edgeKey)) {
                        Vertex fromCompVertex = condensation.getVertex("C" + fromComponent);
                        Vertex toCompVertex = condensation.getVertex("C" + toComponent);
                        condensation.addEdge(fromCompVertex, toCompVertex, 1);
                        addedEdges.add(edgeKey);
                    }
                }
            }
        }

        return condensation;
    }
}