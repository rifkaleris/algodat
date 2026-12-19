package algodat.demo;

import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Edge;
import algodat.graph.Graph;
import algodat.graph.MST;
import java.util.List;

/** Demonstrates Graph, CycleDetection, MST (Kruskal vs Prim) and Dijkstra. */
public final class GraphDemo {
    private GraphDemo() {
    }

    public static void main(String[] args) {
        System.out.println("=== GRAPH DEMO ===");
        combinations();
        cycles();
        mst();
        dijkstra();
    }

    private static void combinations() {
        System.out.println("\n-- The four graph kinds --");
        Graph du = new Graph(3, true, false);
        du.addEdge(0, 1);
        du.addEdge(1, 2);
        du.printGraph();
        Graph dw = new Graph(3, true, true);
        dw.addEdge(0, 1, 4);
        dw.addEdge(1, 2, 7);
        dw.printGraph();
        Graph uu = new Graph(3, false, false);
        uu.addEdge(0, 1);
        uu.addEdge(1, 2);
        uu.printGraph();
        Graph uw = new Graph(3, false, true);
        uw.addEdge(0, 1, 4);
        uw.addEdge(1, 2, 7);
        uw.printGraph();
        try {
            uw.addEdge(0, 2);
        } catch (IllegalStateException e) {
            System.out.println("addEdge(u,v) on weighted graph -> " + e.getMessage());
        }
        try {
            uu.addEdge(0, 2, 5);
        } catch (IllegalStateException e) {
            System.out.println("addEdge(u,v,w) on unweighted graph -> " + e.getMessage());
        }
    }

    private static void cycles() {
        System.out.println("\n-- Cycle detection --");
        Graph dag = new Graph(4, true, false);
        dag.addEdge(0, 1);
        dag.addEdge(0, 2);
        dag.addEdge(1, 3);
        dag.addEdge(2, 3);
        System.out.println("directed diamond (DAG)            : " + CycleDetection.hasCycle(dag) + " (expected false)");

        Graph directedCycle = new Graph(3, true, false);
        directedCycle.addEdge(0, 1);
        directedCycle.addEdge(1, 2);
        directedCycle.addEdge(2, 0);
        System.out.println("directed 0->1->2->0               : " + CycleDetection.hasCycle(directedCycle) + " (expected true)");

        Graph tree = new Graph(4, false, false);
        tree.addEdge(0, 1);
        tree.addEdge(1, 2);
        tree.addEdge(1, 3);
        System.out.println("undirected tree                   : " + CycleDetection.hasCycle(tree) + " (expected false)");

        Graph triangle = new Graph(3, false, false);
        triangle.addEdge(0, 1);
        triangle.addEdge(1, 2);
        triangle.addEdge(2, 0);
        System.out.println("undirected triangle               : " + CycleDetection.hasCycle(triangle) + " (expected true)");

        Graph parallel = new Graph(2, false, false);
        parallel.addEdge(0, 1);
        parallel.addEdge(0, 1);
        System.out.println("undirected parallel edges 0=1     : " + CycleDetection.hasCycle(parallel) + " (expected true)");

        Graph loop = new Graph(2, false, false);
        loop.addEdge(0, 1);
        loop.addEdge(1, 1);
        System.out.println("undirected self-loop on 1         : " + CycleDetection.hasCycle(loop) + " (expected true)");

        Graph twoWay = new Graph(2, true, false);
        twoWay.addEdge(0, 1);
        twoWay.addEdge(1, 0);
        System.out.println("directed 0->1 and 1->0            : " + CycleDetection.hasCycle(twoWay) + " (expected true)");
    }

    private static void mst() {
        System.out.println("\n-- Minimum spanning tree --");
        Graph g = new Graph(9, false, true);
        int[][] edges = {
            {0, 1, 4}, {0, 7, 8}, {1, 2, 8}, {1, 7, 11}, {2, 3, 7}, {2, 8, 2}, {2, 5, 4},
            {3, 4, 9}, {3, 5, 14}, {4, 5, 10}, {5, 6, 2}, {6, 7, 1}, {6, 8, 6}, {7, 8, 7}
        };
        for (int[] e : edges) {
            g.addEdge(e[0], e[1], e[2]);
        }
        List<Edge> kruskal = MST.kruskal(g);
        List<Edge> prim = MST.prim(g);
        System.out.println("Kruskal:");
        MST.printMST(kruskal);
        System.out.println("Prim:");
        MST.printMST(prim);
        System.out.println("Kruskal weight == Prim weight: " + (MST.totalWeight(kruskal) == MST.totalWeight(prim))
                + " (" + MST.totalWeight(kruskal) + ", " + kruskal.size() + " edges = V-1)");
    }

    private static void dijkstra() {
        System.out.println("\n-- Dijkstra --");
        Graph g = new Graph(6, true, true);
        g.addEdge(0, 1, 7);
        g.addEdge(0, 2, 9);
        g.addEdge(0, 5, 14);
        g.addEdge(1, 2, 10);
        g.addEdge(1, 3, 15);
        g.addEdge(2, 3, 11);
        g.addEdge(2, 5, 2);
        g.addEdge(5, 4, 9);
        g.addEdge(3, 4, 6);
        Dijkstra.Result result = Dijkstra.shortestPaths(g, 0);
        result.print();

        Graph withIsland = new Graph(3, false, true);
        withIsland.addEdge(0, 1, 2);
        Dijkstra.shortestPaths(withIsland, 0).print();

        Graph negative = new Graph(2, true, true);
        negative.addEdge(0, 1, -5);
        try {
            Dijkstra.shortestPaths(negative, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("negative weight guard -> " + e.getMessage());
        }
    }
}
