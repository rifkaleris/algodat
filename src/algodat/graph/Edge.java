package algodat.graph;

/**
 * Weighted edge. Natural ordering is by weight, which is what Kruskal's algorithm sorts by.
 * Unweighted graphs store every edge with weight 1.
 * <p>
 * {@code id} identifies the logical edge: the two adjacency entries of an undirected edge share
 * one id, which lets cycle detection tell a parallel edge from the edge it just came along.
 */
public class Edge implements Comparable<Edge> {
    private final int source;
    private final int destination;
    private final int weight;
    final int id;

    public Edge(int source, int destination, int weight) {
        this(source, destination, weight, -1);
    }

    Edge(int source, int destination, int weight, int id) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
        this.id = id;
    }

    public int getSource() {
        return source;
    }

    public int getDestination() {
        return destination;
    }

    public int getWeight() {
        return weight;
    }

    Edge reversed() {
        return new Edge(destination, source, weight, id);
    }

    @Override
    public int compareTo(Edge other) {
        return Integer.compare(weight, other.weight);
    }

    @Override
    public String toString() {
        return source + " -> " + destination + " (w=" + weight + ")";
    }
}
