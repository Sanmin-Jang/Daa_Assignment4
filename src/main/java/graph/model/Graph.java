package graph.model;

import java.util.*;

public class Graph {
    private Map<Vertex, List<Edge>> adjacencyList;
    private Map<String, Vertex> vertices;

    public Graph() {
        this.adjacencyList = new HashMap<>();
        this.vertices = new HashMap<>();
    }

    public void addVertex(Vertex vertex) {
        vertices.put(vertex.getId(), vertex);
        adjacencyList.put(vertex, new ArrayList<>());
    }

    public void addEdge(Vertex from, Vertex to, int weight) {
        if (!adjacencyList.containsKey(from) || !adjacencyList.containsKey(to)) {
            throw new IllegalArgumentException("Vertex not found in graph");
        }
        adjacencyList.get(from).add(new Edge(from, to, weight));
    }

    public List<Edge> getEdges(Vertex vertex) {
        return adjacencyList.getOrDefault(vertex, new ArrayList<>());
    }

    public List<Vertex> getVertices() {
        return new ArrayList<>(vertices.values());
    }

    public Vertex getVertex(String id) {
        return vertices.get(id);
    }

    public Graph getTranspose() {
        Graph transpose = new Graph();

        // Add all vertices
        for (Vertex vertex : getVertices()) {
            transpose.addVertex(new Vertex(vertex.getId(), vertex.getDuration()));
        }

        // Reverse all edges
        for (Vertex vertex : getVertices()) {
            for (Edge edge : getEdges(vertex)) {
                Vertex from = transpose.getVertex(edge.getTo().getId());
                Vertex to = transpose.getVertex(edge.getFrom().getId());
                transpose.addEdge(from, to, edge.getWeight());
            }
        }

        return transpose;
    }
}