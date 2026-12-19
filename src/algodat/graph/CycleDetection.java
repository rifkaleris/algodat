package algodat.graph;

/**
 * Cycle detection by depth-first search. O(V + E) time, O(V) space.
 * <ul>
 *   <li>Directed: three-state DFS (white / gray = on current path / black); a back edge to a gray vertex is a cycle.</li>
 *   <li>Undirected: DFS that remembers the <em>edge</em> it arrived by (not just the parent vertex),
 *       so parallel edges and self-loops count as cycles while the edge back to the parent does not.</li>
 * </ul>
 */
public final class CycleDetection {
    private static final int WHITE = 0;
    private static final int GRAY = 1;
    private static final int BLACK = 2;

    private CycleDetection() {
    }

    public static boolean hasCycle(Graph graph) {
        return graph.isDirected() ? hasDirectedCycle(graph) : hasUndirectedCycle(graph);
    }

    private static boolean hasDirectedCycle(Graph graph) {
        int[] state = new int[graph.getVertexCount()];
        for (int v = 0; v < state.length; v++) {
            if (state[v] == WHITE && dfsDirected(graph, v, state)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfsDirected(Graph graph, int u, int[] state) {
        state[u] = GRAY;
        for (Edge e : graph.getAdjacent(u)) {
            int v = e.getDestination();
            if (state[v] == GRAY) {
                return true;
            }
            if (state[v] == WHITE && dfsDirected(graph, v, state)) {
                return true;
            }
        }
        state[u] = BLACK;
        return false;
    }

    private static boolean hasUndirectedCycle(Graph graph) {
        boolean[] visited = new boolean[graph.getVertexCount()];
        for (int v = 0; v < visited.length; v++) {
            if (!visited[v] && dfsUndirected(graph, v, -1, visited)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfsUndirected(Graph graph, int u, int parentEdgeId, boolean[] visited) {
        visited[u] = true;
        for (Edge e : graph.getAdjacent(u)) {
            if (e.id == parentEdgeId) {
                continue;
            }
            int v = e.getDestination();
            if (visited[v] || dfsUndirected(graph, v, e.id, visited)) {
                return true;
            }
        }
        return false;
    }
}
