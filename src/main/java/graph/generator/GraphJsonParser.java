package graph.generator;

import graph.model.*;
import com.google.gson.Gson;
import java.io.*;

public class GraphJsonParser {
    private static final Gson gson = new Gson();

    public static Graph parseGraphFromFile(String filename) {
        try (FileReader reader = new FileReader("data/" + filename)) {
            GraphData data = gson.fromJson(reader, GraphData.class);
            return convertToGraph(data);
        } catch (IOException e) {
            throw new RuntimeException("Error at reading file" + filename, e);
        }
    }

    private static Graph convertToGraph(GraphData data) {
        Graph graph = new Graph();

        for (GraphGenerator.VertexData vertexData : data.vertices) {
            graph.addVertex(new Vertex(vertexData.id, vertexData.duration));
        }

        for (GraphGenerator.EdgeData edgeData : data.edges) {
            Vertex from = graph.getVertex(edgeData.from);
            Vertex to = graph.getVertex(edgeData.to);
            if (from != null && to != null) {
                graph.addEdge(from, to, edgeData.weight);
            }
        }

        return graph;
    }

    static class GraphData {
        GraphGenerator.VertexData[] vertices;
        GraphGenerator.EdgeData[] edges;
    }
}