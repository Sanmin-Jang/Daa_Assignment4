package graph.model;

public class Vertex {
    private String id;
    private int duration;

    public Vertex(String id, int duration) {
        this.id = id;
        this.duration = duration;
    }

    // Getters and setters
    public String getId() { return id; }
    public int getDuration() { return duration; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vertex vertex = (Vertex) obj;
        return id.equals(vertex.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return id;
    }
}