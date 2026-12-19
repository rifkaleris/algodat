| [Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | **[ Graph ]** | [Technical Report](TECHNICAL_REPORT.md) |
|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|

---

# Graph — `algodat.graph`

An adjacency-list graph supporting all four combinations of directed/undirected and weighted/unweighted, with cycle detection, minimum spanning trees and shortest paths. Vertices are the integers `0 .. n-1`; weights are `int`.

## Overview

| Class | Description |
|---|---|
| `Edge` | Edge with `source`, `destination`, `weight`; `Comparable<Edge>` by weight |
| `Graph` | Adjacency list + unique edge list; directed/undirected x weighted/unweighted |
| `CycleDetection` | `hasCycle(Graph)` for directed (3-state DFS) and undirected (edge-tracking DFS) graphs |
| `MST` | `kruskal`, `prim`, `totalWeight`, `printMST` |
| `Dijkstra` | `shortestPaths(Graph, source)` returning a `Result` with distances and paths |

**Graph rules**

- `addEdge(u, v)` is only valid on an **unweighted** graph (the edge is stored with weight 1); `addEdge(u, v, w)` is only valid on a **weighted** graph. The wrong overload throws `IllegalStateException`; out-of-range vertices throw `IllegalArgumentException`.
- `getEdges()` lists each logical edge exactly once. For undirected graphs the adjacency list holds both directions, and the two entries share an internal edge id.
- Parallel edges and self-loops are allowed.
- `CycleDetection` uses a 3-state DFS (white / gray / black) for directed graphs. For undirected graphs it tracks the *edge* it arrived by, so a parallel edge or self-loop is reported as a cycle while the edge back to the parent is not.
- `MST` works on undirected weighted graphs; on a disconnected graph it returns a minimum spanning forest. `kruskal` uses an internal Disjoint Set with path compression and union by rank.
- `Dijkstra` throws `IllegalArgumentException` if any edge weight is negative, and skips stale priority-queue entries.

## API Reference

| Class | Member | Description |
|---|---|---|
| `Edge` | `getSource()`, `getDestination()`, `getWeight()`, `compareTo` | Accessors; ordering by weight |
| `Graph` | `Graph(int vertices, boolean directed, boolean weighted)` | Create an empty graph |
| `Graph` | `void addEdge(int u, int v)` | Unweighted graphs only (weight 1); else `IllegalStateException` |
| `Graph` | `void addEdge(int u, int v, int weight)` | Weighted graphs only; else `IllegalStateException` |
| `Graph` | `getVertexCount()`, `getEdgeCount()`, `isDirected()`, `isWeighted()` | Properties |
| `Graph` | `List<Edge> getAdjacent(int v)`, `List<Edge> getEdges()` | Outgoing edges of a vertex; each logical edge once |
| `Graph` | `printGraph()` | Print the adjacency list |
| `CycleDetection` | `static boolean hasCycle(Graph)` | Detects a cycle in any graph kind |
| `MST` | `static List<Edge> kruskal(Graph)` | Edge-sorting MST with Disjoint Set |
| `MST` | `static List<Edge> prim(Graph)` | Min-heap MST |
| `MST` | `static int totalWeight(List<Edge>)`, `static void printMST(List<Edge>)` | Total weight and printing |
| `Dijkstra` | `static Dijkstra.Result shortestPaths(Graph, int source)` | Rejects negative weights |
| `Dijkstra.Result` | `distanceTo(int)`, `isReachable(int)`, `pathTo(int)`, `getSource()`, `print()` | `distanceTo` is `Long.MAX_VALUE` if unreachable; `pathTo` is empty if unreachable |

## Time & Space Complexity

| Operation | Time | Space |
|---|---|---|
| `Graph.addEdge` | O(1) | O(1) |
| `CycleDetection.hasCycle` | O(V + E) | O(V) |
| `MST.kruskal` | O(E log E) | O(V + E) |
| `MST.prim` | O(E log V) | O(V + E) |
| `Dijkstra.shortestPaths` | O((V + E) log V) | O(V + E) |
| `Dijkstra.Result.pathTo` | O(path length) | O(path length) |
| Graph storage | n/a | O(V + E) |

V is the number of vertices and E the number of edges.

## Java Usage Example

```java
import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Graph;
import algodat.graph.MST;

public class GraphExample {
    public static void main(String[] args) {
        Graph g = new Graph(4, false, true);      // undirected, weighted
        g.addEdge(0, 1, 1);
        g.addEdge(1, 2, 2);
        g.addEdge(0, 2, 4);
        g.addEdge(2, 3, 3);
        System.out.println(MST.totalWeight(MST.kruskal(g)));   // 6
        System.out.println(MST.totalWeight(MST.prim(g)));      // 6
        System.out.println(CycleDetection.hasCycle(g));        // true (0-1-2 triangle)

        Dijkstra.Result r = Dijkstra.shortestPaths(g, 0);
        System.out.println(r.distanceTo(3));      // 6
        System.out.println(r.pathTo(3));          // [0, 1, 2, 3]

        Graph dag = new Graph(3, true, false);    // directed, unweighted
        dag.addEdge(0, 1);
        dag.addEdge(1, 2);
        System.out.println(CycleDetection.hasCycle(dag));      // false
    }
}
```

## Run the Demo

```bash
# compile once (see README Quick Start), then:
java -cp out algodat.demo.GraphDemo
# or from the packaged jar:
java -cp out/algodat.jar algodat.demo.GraphDemo
```

---

[← Prev: Tree](TREE.md) | [Home](../README.md) | [Next: Technical Report →](TECHNICAL_REPORT.md)
