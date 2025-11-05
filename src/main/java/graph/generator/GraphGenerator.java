package graph.generator;

import graph.model.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.util.*;

public class GraphGenerator {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private static final String DATA_DIR = "data/";

    public static void main(String[] args) {
        createDataDirectory();
        generateAllDatasets();
        System.out.println("✅" + DATA_DIR);
    }

    private static void createDataDirectory() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    private static void generateAllDatasets() {
        // Small datasets (6-10 nodes)
        generateSmallDataset1();
        generateSmallDataset2();
        generateSmallDataset3();

        // Medium datasets (10-20 nodes)
        generateMediumDataset1();
        generateMediumDataset2();
        generateMediumDataset3();

        // Large datasets (20-50 nodes)
        generateLargeDataset1();
        generateLargeDataset2();
        generateLargeDataset3();
    }

    // ===== SMALL DATASETS (6-10 nodes) =====

    private static void generateSmallDataset1() {
        GraphData data = new GraphData();

        for (int i = 0; i < 8; i++) {
            data.addVertex("T" + i, 1 + (int)(Math.random() * 5));
        }

        data.addEdge("T0", "T1", 2);
        data.addEdge("T0", "T2", 1);
        data.addEdge("T1", "T3", 3);
        data.addEdge("T1", "T4", 2);
        data.addEdge("T2", "T4", 1);
        data.addEdge("T2", "T5", 4);
        data.addEdge("T3", "T6", 2);
        data.addEdge("T4", "T6", 3);
        data.addEdge("T5", "T7", 1);
        data.addEdge("T6", "T7", 2);

        saveToFile(data, "small_dag_8_10.json");
    }

    private static void generateSmallDataset2() {
        GraphData data = new GraphData();

        for (int i = 0; i < 7; i++) {
            data.addVertex("T" + i, 1 + (int)(Math.random() * 5));
        }

        data.addEdge("T0", "T1", 1);
        data.addEdge("T1", "T2", 2);
        data.addEdge("T2", "T0", 1); // Cycle

        data.addEdge("T0", "T3", 3);
        data.addEdge("T1", "T4", 2);
        data.addEdge("T3", "T5", 1);
        data.addEdge("T4", "T5", 2);
        data.addEdge("T5", "T6", 3);
        data.addEdge("T2", "T6", 1);

        saveToFile(data, "small_cycle_7_9.json");
    }

    private static void generateSmallDataset3() {
        GraphData data = new GraphData();

        for (int i = 0; i < 9; i++) {
            data.addVertex("T" + i, 1 + (int)(Math.random() * 5));
        }

        data.addEdge("T0", "T1", 1);
        data.addEdge("T1", "T2", 2);
        data.addEdge("T2", "T0", 1);

        data.addEdge("T3", "T4", 2);
        data.addEdge("T4", "T5", 1);
        data.addEdge("T5", "T3", 3);

        data.addEdge("T0", "T3", 2);
        data.addEdge("T2", "T6", 1);
        data.addEdge("T4", "T7", 2);
        data.addEdge("T6", "T8", 3);
        data.addEdge("T7", "T8", 1);
        data.addEdge("T5", "T8", 2);

        saveToFile(data, "small_two_cycles_9_12.json");
    }

    // ===== MEDIUM DATASETS (10-20 nodes) =====

    private static void generateMediumDataset1() {
        GraphData data = new GraphData();

        for (int i = 0; i < 15; i++) {
            data.addVertex("T" + i, 1 + (int)(Math.random() * 5));
        }

        data.addEdge("T0", "T1", 1);
        data.addEdge("T1", "T2", 2);
        data.addEdge("T2", "T0", 1);

        data.addEdge("T3", "T4", 2);
        data.addEdge("T4", "T3", 1);

        data.addEdge("T5", "T6", 1);
        data.addEdge("T6", "T7", 2);
        data.addEdge("T7", "T5", 1);

        data.addEdge("T0", "T3", 3);
        data.addEdge("T1", "T5", 2);
        data.addEdge("T4", "T8", 1);
        data.addEdge("T5", "T9", 2);

        data.addEdge("T8", "T10", 1);
        data.addEdge("T9", "T10", 2);
        data.addEdge("T10", "T11", 3);
        data.addEdge("T11", "T12", 1);
        data.addEdge("T12", "T13", 2);
        data.addEdge("T13", "T14", 1);
        data.addEdge("T7", "T14", 2);

        saveToFile(data, "medium_mixed_15_18.json");
    }

    private static void generateMediumDataset2() {
        GraphData data = new GraphData();

        for (int i = 0; i < 12; i++) {
            data.addVertex("T" + i, 1 + (int)(Math.random() * 5));
        }

        int[][] edges = {
                {0,1}, {0,2}, {0,3}, {1,4}, {1,5}, {2,4}, {2,6}, {3,5}, {3,6},
                {4,7}, {4,8}, {5,7}, {5,9}, {6,8}, {6,9}, {7,10}, {7,11}, {8,10},
                {8,11}, {9,10}, {9,11}, {1,7}, {2,9}, {3,8}, {4,10}
        };

        for (int[] edge : edges) {
            data.addEdge("T" + edge[0], "T" + edge[1], 1 + (int)(Math.random() * 4));
        }

        saveToFile(data, "medium_dense_dag_12_25.json");
    }


    private static void generateMediumDataset3() {
        GraphData data = new GraphData();

        for (int i = 0; i < 18; i++) {
            data.addVertex("T" + i, 1 + (int)(Math.random() * 5));
        }

        data.addEdge("T0", "T1", 1);
        data.addEdge("T1", "T2", 2);
        data.addEdge("T2", "T3", 1);
        data.addEdge("T3", "T4", 2);
        data.addEdge("T4", "T0", 1);
        data.addEdge("T1", "T3", 1);
        data.addEdge("T5", "T6", 2);
        data.addEdge("T6", "T5", 1);

        data.addEdge("T0", "T7", 3);
        data.addEdge("T3", "T8", 2);
        data.addEdge("T5", "T9", 1);
        data.addEdge("T7", "T10", 2);
        data.addEdge("T8", "T10", 1);
        data.addEdge("T9", "T11", 3);
        data.addEdge("T10", "T12", 2);
        data.addEdge("T11", "T13", 1);
        data.addEdge("T12", "T14", 2);
        data.addEdge("T13", "T15", 1);
        data.addEdge("T14", "T16", 3);
        data.addEdge("T15", "T17", 2);

        saveToFile(data, "medium_sparse_18_20.json");
    }

    // ===== LARGE DATASETS (20-50 nodes) =====

    private static void generateLargeDataset1() {
        GraphData data = new GraphData();

        for (int i = 0; i < 35; i++) {
            data.addVertex("T" + i, 1 + (int)(Math.random() * 5));
        }

        createCycle(data, 0, 3);  // SCC 1: T0-T2
        createCycle(data, 3, 6);  // SCC 2: T3-T5
        createCycle(data, 6, 10); // SCC 3: T6-T9
        createCycle(data, 10, 12); // SCC 4: T10-T11

        data.addEdge("T0", "T3", 2);
        data.addEdge("T1", "T6", 3);
        data.addEdge("T4", "T10", 1);
        data.addEdge("T7", "T12", 2);

        for (int i = 12; i < 30; i++) {
            if (i < 29) {
                data.addEdge("T" + i, "T" + (i + 1), 1 + (int)(Math.random() * 3));
            }
        }

        data.addEdge("T15", "T20", 2);
        data.addEdge("T18", "T25", 1);
        data.addEdge("T22", "T28", 3);

        data.addEdge("T29", "T30", 2);
        data.addEdge("T29", "T31", 1);
        data.addEdge("T30", "T32", 3);
        data.addEdge("T31", "T32", 2);
        data.addEdge("T32", "T33", 1);
        data.addEdge("T32", "T34", 2);

        saveToFile(data, "large_complex_35_45.json");
    }

    private static void generateLargeDataset2() {
        GraphData data = new GraphData();

        for (int i = 0; i < 28; i++) {
            data.addVertex("T" + i, 1 + (int)(Math.random() * 5));
        }

        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 2; j++) {
                int target = i + 1 + (int)(Math.random() * 5);
                if (target < 28) {
                    data.addEdge("T" + i, "T" + target, 1 + (int)(Math.random() * 3));
                }
            }
        }

        data.addEdge("T5", "T8", 2);
        data.addEdge("T8", "T11", 1);
        data.addEdge("T11", "T5", 1); // Cycle 1

        data.addEdge("T15", "T18", 3);
        data.addEdge("T18", "T15", 2); // Cycle 2

        saveToFile(data, "large_almost_dag_28_35.json");
    }


    private static void generateLargeDataset3() {
        GraphData data = new GraphData();

        for (int i = 0; i < 45; i++) {
            data.addVertex("T" + i, 1 + (int)(Math.random() * 5));
        }

        createCycle(data, 0, 4);   // SCC 1: 4 nodes
        createCycle(data, 4, 8);   // SCC 2: 4 nodes
        createCycle(data, 8, 12);  // SCC 3: 4 nodes
        createCycle(data, 12, 15); // SCC 4: 3 nodes
        createCycle(data, 15, 18); // SCC 5: 3 nodes

        connectComponents(data, 0, 4, 4, 8);
        connectComponents(data, 4, 8, 8, 12);
        connectComponents(data, 8, 12, 12, 15);
        connectComponents(data, 12, 15, 15, 18);

        for (int i = 18; i < 40; i++) {
            if (i < 39) {
                data.addEdge("T" + i, "T" + (i + 1), 1 + (int)(Math.random() * 3));
            }
        }

        data.addEdge("T2", "T18", 2);
        data.addEdge("T6", "T20", 3);
        data.addEdge("T10", "T22", 1);
        data.addEdge("T13", "T25", 2);
        data.addEdge("T16", "T28", 3);

        data.addEdge("T39", "T40", 1);
        data.addEdge("T39", "T41", 2);
        data.addEdge("T40", "T42", 3);
        data.addEdge("T41", "T42", 1);
        data.addEdge("T42", "T43", 2);
        data.addEdge("T42", "T44", 1);

        saveToFile(data, "large_multiple_scc_45_60.json");
    }

    // ===== UTILITY METHODS =====

    private static void createCycle(GraphData data, int start, int end) {
        for (int i = start; i < end - 1; i++) {
            data.addEdge("T" + i, "T" + (i + 1), 1 + (int)(Math.random() * 3));
        }
        data.addEdge("T" + (end - 1), "T" + start, 1 + (int)(Math.random() * 3));

        if (end - start > 2) {
            data.addEdge("T" + start, "T" + (end - 1), 1 + (int)(Math.random() * 2));
        }
    }

    private static void connectComponents(GraphData data, int start1, int end1, int start2, int end2) {
        int numConnections = 2 + (int)(Math.random() * 3);
        for (int i = 0; i < numConnections; i++) {
            int from = start1 + (int)(Math.random() * (end1 - start1));
            int to = start2 + (int)(Math.random() * (end2 - start2));
            data.addEdge("T" + from, "T" + to, 1 + (int)(Math.random() * 3));
        }
    }

    private static void saveToFile(GraphData data, String filename) {
        try (FileWriter writer = new FileWriter(DATA_DIR + filename)) {
            gson.toJson(data, writer);
            System.out.println("✅ " + filename + " Vertices: " + data.vertices.size() +
                    "Edges: " + data.edges.size());
        } catch (IOException e) {
            System.err.println("❌" + filename + ": " + e.getMessage());
        }
    }

    // ===== DATA MODEL FOR JSON =====

    static class GraphData {
        List<VertexData> vertices = new ArrayList<>();
        List<EdgeData> edges = new ArrayList<>();

        void addVertex(String id, int duration) {
            vertices.add(new VertexData(id, duration));
        }

        void addEdge(String from, String to, int weight) {
            edges.add(new EdgeData(from, to, weight));
        }
    }

    static class VertexData {
        String id;
        int duration;

        VertexData(String id, int duration) {
            this.id = id;
            this.duration = duration;
        }
    }

    static class EdgeData {
        String from;
        String to;
        int weight;

        EdgeData(String from, String to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }
}