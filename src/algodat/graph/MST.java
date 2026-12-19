package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Minimum spanning tree algorithms for <b>undirected weighted</b> graphs.
 * On a disconnected graph both return a minimum spanning <em>forest</em>.
 * <ul>
 *   <li>{@link #kruskal}: sort edges + Disjoint Set (path compression, union by rank), O(E log E).</li>
 *   <li>{@link #prim}: grow from a vertex with a min-heap of crossing edges, O(E log V).</li>
 * </ul>
 */
public final class MST {
    private MST() {
    }

    public static List<Edge> kruskal(Graph graph) {
        requireUndirectedWeighted(graph);
        List<Edge> sorted = new ArrayList<>(graph.getEdges());
        Collections.sort(sorted);
        DisjointSet sets = new DisjointSet(graph.getVertexCount());
        List<Edge> result = new ArrayList<>();
        for (Edge e : sorted) {
            if (sets.union(e.getSource(), e.getDestination())) {
                result.add(e);
            }
        }
        return result;
    }

    public static List<Edge> prim(Graph graph) {
        requireUndirectedWeighted(graph);
        int n = graph.getVertexCount();
        boolean[] inTree = new boolean[n];
        List<Edge> result = new ArrayList<>();
        for (int start = 0; start < n; start++) {
            if (inTree[start]) {
                continue;
            }
            java.util.PriorityQueue<Edge> heap = new java.util.PriorityQueue<>();
            inTree[start] = true;
            heap.addAll(graph.getAdjacent(start));
            while (!heap.isEmpty()) {
                Edge e = heap.poll();
                int v = e.getDestination();
                if (inTree[v]) {
                    continue;
                }
                inTree[v] = true;
                result.add(e);
                for (Edge next : graph.getAdjacent(v)) {
                    if (!inTree[next.getDestination()]) {
                        heap.add(next);
                    }
                }
            }
        }
        return result;
    }

    public static int totalWeight(List<Edge> mst) {
        int total = 0;
        for (Edge e : mst) {
            total += e.getWeight();
        }
        return total;
    }

    public static void printMST(List<Edge> mst) {
        for (Edge e : mst) {
            System.out.println("  " + e.getSource() + " - " + e.getDestination() + "  (w=" + e.getWeight() + ")");
        }
        System.out.println("  Total weight = " + totalWeight(mst));
    }

    private static void requireUndirectedWeighted(Graph graph) {
        if (graph.isDirected() || !graph.isWeighted()) {
            throw new IllegalArgumentException("MST requires an undirected, weighted graph");
        }
    }

    /** Disjoint Set (union-find) with path compression and union by rank. Internal to this class. */
    private static final class DisjointSet {
        private final int[] parent;
        private final int[] rank;

        DisjointSet(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        /** Returns {@code false} if a and b were already in the same set. */
        boolean union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) {
                return false;
            }
            if (rank[ra] < rank[rb]) {
                parent[ra] = rb;
            } else if (rank[ra] > rank[rb]) {
                parent[rb] = ra;
            } else {
                parent[rb] = ra;
                rank[ra]++;
            }
            return true;
        }
    }
}
