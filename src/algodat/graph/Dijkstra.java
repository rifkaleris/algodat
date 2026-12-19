package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Dijkstra's single-source shortest paths using a min-heap. O((V + E) log V).
 * Rejects graphs containing a negative weight, and skips stale heap entries
 * (an entry whose distance is already worse than the best known one).
 */
public final class Dijkstra {
    private Dijkstra() {
    }

    /** Distances and predecessor tree from one source. */
    public static final class Result {
        private final int source;
        private final long[] dist;
        private final int[] prev;

        private Result(int source, long[] dist, int[] prev) {
            this.source = source;
            this.dist = dist;
            this.prev = prev;
        }

        public int getSource() {
            return source;
        }

        public boolean isReachable(int v) {
            return dist[v] != Long.MAX_VALUE;
        }

        /** Shortest distance to {@code v}, or {@link Long#MAX_VALUE} if unreachable. */
        public long distanceTo(int v) {
            return dist[v];
        }

        /** Vertices from the source to {@code v} inclusive; empty if unreachable. */
        public List<Integer> pathTo(int v) {
            List<Integer> path = new ArrayList<>();
            if (!isReachable(v)) {
                return path;
            }
            for (int at = v; at != -1; at = prev[at]) {
                path.add(at);
            }
            Collections.reverse(path);
            return path;
        }

        public void print() {
            System.out.println("  Shortest paths from " + source + ":");
            for (int v = 0; v < dist.length; v++) {
                if (isReachable(v)) {
                    System.out.println("    to " + v + ": distance " + dist[v] + ", path " + pathTo(v));
                } else {
                    System.out.println("    to " + v + ": unreachable");
                }
            }
        }
    }

    public static Result shortestPaths(Graph graph, int source) {
        int n = graph.getVertexCount();
        if (source < 0 || source >= n) {
            throw new IllegalArgumentException("Source out of range: " + source);
        }
        for (Edge e : graph.getEdges()) {
            if (e.getWeight() < 0) {
                throw new IllegalArgumentException(
                        "Dijkstra does not support negative weights: " + e);
            }
        }
        long[] dist = new long[n];
        int[] prev = new int[n];
        java.util.Arrays.fill(dist, Long.MAX_VALUE);
        java.util.Arrays.fill(prev, -1);
        dist[source] = 0;

        java.util.PriorityQueue<long[]> heap =
                new java.util.PriorityQueue<>(Comparator.comparingLong((long[] a) -> a[0]));
        heap.add(new long[] {0, source});
        while (!heap.isEmpty()) {
            long[] top = heap.poll();
            int u = (int) top[1];
            if (top[0] > dist[u]) {
                continue;               // stale entry
            }
            for (Edge e : graph.getAdjacent(u)) {
                int v = e.getDestination();
                long candidate = dist[u] + e.getWeight();
                if (candidate < dist[v]) {
                    dist[v] = candidate;
                    prev[v] = u;
                    heap.add(new long[] {candidate, v});
                }
            }
        }
        return new Result(source, dist, prev);
    }
}
