package metrics;

public class Metrics {
    private long startTime;
    private int operationCount;
    private String algorithmName;

    public Metrics(String algorithmName) {
        this.algorithmName = algorithmName;
        this.operationCount = 0;
    }

    public void start() {
        this.startTime = System.nanoTime();
        this.operationCount = 0;
    }

    public void incrementOperation() {
        operationCount++;
    }

    public void printMetrics() {
        long endTime = System.nanoTime();
        long duration = (endTime - startTime) / 1000000; // Convert to milliseconds

        System.out.println("=== " + algorithmName + " Metrics ===");
        System.out.println("Time: " + duration + " ms");
        System.out.println("Operations: " + operationCount);
        System.out.println();
    }

    // Getters
    public int getOperationCount() { return operationCount; }
    public long getDuration() {
        return (System.nanoTime() - startTime) / 1000000;
    }
}