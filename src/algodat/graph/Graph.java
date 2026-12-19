package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Graph over vertices {@code 0..n-1}, stored as an adjacency list plus a list of unique edges.
 * Supports all four combinations of directed/undirected and weighted/unweighted.
 * Parallel edges and self-loops are allowed.
 * <p>
 * {@code addEdge} is strictly validated: a weighted graph requires {@link #addEdge(int, int, int)},
 * an unweighted graph requires {@link #addEdge(int, int)}; using the wrong overload throws
 * {@link IllegalStateException}.
 */
public class Graph {
    private final int vertexCount;
    private final boolean directed;
    private final boolean weighted;
    private final List<List<Edge>> adjacency = new ArrayList<>();
    private final List<Edge> edges = new ArrayList<>();

    public Graph(int vertexCount, boolean directed, boolean weighted) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("Vertex count must be >= 0: " + vertexCount);
        }
        this.vertexCount = vertexCount;
        this.directed = directed;
        this.weighted = weighted;
        for (int i = 0; i < vertexCount; i++) {
            adjacency.add(new ArrayList<>());
        }
    }

    /** Adds an edge to an <b>unweighted</b> graph (stored with weight 1). */
    public void addEdge(int u, int v) {
        if (weighted) {
            throw new IllegalStateException("Weighted graph: use addEdge(u, v, weight)");
        }
        add(u, v, 1);
    }

    /** Adds an edge to a <b>weighted</b> graph. */
    public void addEdge(int u, int v, int weight) {
        if (!weighted) {
            throw new IllegalStateException("Unweighted graph: use addEdge(u, v)");
        }
        add(u, v, weight);
    }

    private void add(int u, int v, int weight) {
        checkVertex(u);
        checkVertex(v);
        Edge edge = new Edge(u, v, weight, edges.size());
        edges.add(edge);
        adjacency.get(u).add(edge);
        if (!directed && u != v) {
            adjacency.get(v).add(edge.reversed());
        }
    }

    private void checkVertex(int v) {
        if (v < 0 || v >= vertexCount) {
            throw new IllegalArgumentException("Vertex out of range: " + v);
        }
    }

    public int getVertexCount() {
        return vertexCount;
    }

    public int getEdgeCount() {
        return edges.size();
    }

    public boolean isDirected() {
        return directed;
    }

    public boolean isWeighted() {
        return weighted;
    }

    /** Outgoing edges of {@code v} (for undirected graphs: all incident edges, oriented away from v). */
    public List<Edge> getAdjacent(int v) {
        checkVertex(v);
        return Collections.unmodifiableList(adjacency.get(v));
    }

    /** Each logical edge exactly once, in insertion order. */
    public List<Edge> getEdges() {
        return Collections.unmodifiableList(edges);
    }

    public void printGraph() {
        System.out.println((directed ? "Directed" : "Undirected") + ", "
                + (weighted ? "weighted" : "unweighted") + " graph: "
                + vertexCount + " vertices, " + edges.size() + " edges");
        for (int v = 0; v < vertexCount; v++) {
            StringBuilder sb = new StringBuilder("  " + v + " :");
            for (Edge e : adjacency.get(v)) {
                sb.append(' ').append(e.getDestination());
                if (weighted) {
                    sb.append('(').append(e.getWeight()).append(')');
                }
            }
            System.out.println(sb);
        }
    }
}
