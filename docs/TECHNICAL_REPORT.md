| [Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | **[ Technical Report ]** |
|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|

---

# Technical Report

## 1. Overview

Algodat is a dependency-free Java 17+ library of classic data structures and algorithms. It contains 45 source files (3695 lines) in seven packages, runnable demos for every module, and a self-test runner that needs no test framework. Only the JDK standard library is used (`java.util` collections for return values, plus `java.util.PriorityQueue` inside `MST.prim` and `Dijkstra`).

## 2. ADT and Library Design

### Design principles

- **One abstract list ADT.** `LinkedList<T>` fixes the contract (`head`, `tail`, `length`, CRUD, `printList`, `rebuildLinks`). Four implementations share it, so algorithms such as sorting are written once against the ADT.
- **Template hook for invariants.** `SinglyLinkedList` and `DoublyLinkedList` call a protected `link()` after every structural change. The circular subclasses override only that hook, which guarantees `tail.next == head` (and `head.prev == tail`) in every constructor and operation without duplicating the CRUD code.
- **Composition over inheritance for Stack and Queue.** `LinkedStack`, `LinkedQueue` and `DoublyLinkedQueue` wrap a list instead of extending it, so their public API exposes only stack or queue operations.
- **Sorting through detach / attach.** Each sort breaks the circular link, sorts the plain `next` chain, then installs it with `setHead`/`setTail` and `rebuildLinks()`. One implementation serves all four list types and keeps their invariants.
- **Edge identity in graphs.** Undirected edges are stored twice in the adjacency list but share an id, so cycle detection can distinguish a parallel edge from the edge it just traversed.
- **Fail fast.** Invalid indexes, empty-structure access, wrong `addEdge` overloads, negative Dijkstra weights and malformed expressions all throw descriptive exceptions.

### ADT overview

| ADT / abstraction | Defined in | Implementations |
|---|---|---|
| Linked list (`LinkedList<T>`, abstract class) | `algodat.linkedlist` | `SinglyLinkedList`, `CircularSinglyLinkedList`, `DoublyLinkedList`, `CircularDoublyLinkedList` |
| Stack (`Stack<T>`, interface) | `algodat.stack` | `LinkedStack` (composes `SinglyLinkedList`) |
| Queue (`Queue<T>`, interface) | `algodat.queue` | `LinkedQueue` (`SinglyLinkedList`), `DoublyLinkedQueue` (`DoublyLinkedList`), `CircularArrayQueue` |
| Priority queue | `algodat.queue` | `PriorityQueue` over a sorted `SinglyLinkedList<PriorityNode<T>>` |
| Binary tree | `algodat.tree` | `BinaryTree`, `BinarySearchTree` (extends), `HeapTree` (array based) |
| Graph | `algodat.graph` | `Graph` (adjacency list + edge list) with `CycleDetection`, `MST`, `Dijkstra` as algorithm classes |

### Package dependency diagram

```mermaid
flowchart TD
    demo["algodat.demo"] --> linkedlist["algodat.linkedlist"]
    demo --> sorting["algodat.sorting"]
    demo --> stack["algodat.stack"]
    demo --> queue["algodat.queue"]
    demo --> tree["algodat.tree"]
    demo --> graphpkg["algodat.graph"]
    demo --> ooppkg["algodat.oop"]
    sorting --> linkedlist
    stack --> linkedlist
    queue --> linkedlist
    tree --> queue
```

`algodat.graph` and `algodat.oop` depend on nothing else in the library. `algodat.tree` depends on `algodat.queue` (level-order traversal and insert use `LinkedQueue`). `algodat.demo` depends on every package.

## 3. Complexity Summary Matrix

| Module | Operation | Best | Average | Worst | Space |
|---|---|---|---|---|---|
| Singly list | addFirst / addLast / removeFirst | O(1) | O(1) | O(1) | O(1) |
| Singly list | removeLast, insert(i), remove(i), get(i), set(i) | O(1) | O(n) | O(n) | O(1) |
| Circular singly list | same as singly list | O(1) | O(n) | O(n) | O(1) |
| Doubly / circular doubly list | addFirst / addLast / removeFirst / removeLast | O(1) | O(1) | O(1) | O(1) |
| Doubly / circular doubly list | insert(i), remove(i), get(i), set(i) | O(1) | O(n/2) | O(n/2) | O(1) |
| Sorting | BubbleSort | O(n) | O(n²) | O(n²) | O(1) |
| Sorting | SelectionSort | O(n²) | O(n²) | O(n²) | O(1) |
| Sorting | InsertionSort | O(n) | O(n²) | O(n²) | O(1) |
| Sorting | MergeSort | O(n log n) | O(n log n) | O(n log n) | O(log n) |
| Sorting | QuickSort | O(n log n) | O(n log n) | O(n²) | O(log n) to O(n) |
| Stack | push / pop / peek | O(1) | O(1) | O(1) | O(1) |
| Stack | InfixToPostfix.convert / evaluate | O(n) | O(n) | O(n) | O(n) |
| Queue | LinkedQueue / DoublyLinkedQueue / CircularArrayQueue: enqueue, dequeue, peek | O(1) | O(1) | O(1) | O(1) |
| Queue | PriorityQueue.enqueue | O(1) | O(n) | O(n) | O(1) |
| Queue | PriorityQueue.dequeue / peek | O(1) | O(1) | O(1) | O(1) |
| Binary tree | insert (level order) | O(1) | O(n) | O(n) | O(n) queue |
| Binary tree | traversals, height | O(n) | O(n) | O(n) | O(h) |
| Binary search tree | insert, search, findMin/Max, delete | O(1) | O(log n) | O(n) | O(1) iterative, O(h) delete |
| Heap | insert, extractRoot | O(1) | O(log n) | O(log n) | O(1) |
| Heap | peek | O(1) | O(1) | O(1) | O(1) |
| Heap | buildHeap | O(n) | O(n) | O(n) | O(1) |
| Graph | addEdge | O(1) | O(1) | O(1) | O(1) |
| Graph | CycleDetection.hasCycle | O(1) early exit | O(V + E) | O(V + E) | O(V) |
| Graph | MST.kruskal | O(E log E) | O(E log E) | O(E log E) | O(V + E) |
| Graph | MST.prim | O(E log V) | O(E log V) | O(E log V) | O(V + E) |
| Graph | Dijkstra.shortestPaths | O((V + E) log V) | O((V + E) log V) | O((V + E) log V) | O(V + E) |

`n` = elements, `h` = tree height, `V` = vertices, `E` = edges.

## 4. Testing & Evaluation

Every figure below was produced by running the commands shown on this repository's sources (JDK 21; the code targets Java 17+ and uses no later language features).

### Verification checklist

| # | Check | Command | Result |
|---|---|---|---|
| 1 | Compile all sources | `javac -Xlint:all -d out $(find src -name '*.java')` (also with `-source 17 -target 17`) | 0 errors, 0 warnings, on JDK 21 and at the Java 17 language level (45 source files, 3695 lines) |
| 2 | Run every demo | `java -cp out algodat.demo.AllDemos` | All 7 demos ran; every printed check matched its expected value (details below) |
| 3 | Automated self test | `java -cp out algodat.demo.SelfTest` | 1167 checks passed, 0 failed |
| 4 | Package and run from jar | `jar cf out/algodat.jar -C out .` then `java -cp out/algodat.jar algodat.demo.AllDemos` | Jar built (60 entries, 0 nested `.jar` files); demo output from the jar identical to the directory run |
| 5 | Markdown links | link checker over `README.md` and `docs/*.md` | 92 relative links checked, 0 broken |
| 6 | Stray class files | `find . -name '*.class' -not -path './out/*'` | 0 files outside `out/` |

### Automated self test (`algodat.demo.SelfTest`)

| Module | Checks passed | Checks failed | What is checked |
|---|---|---|---|
| linkedlist | 64 | 0 | CRUD on all 4 list types, edge cases, exceptions, 2000 random operations per type compared against `ArrayList`, invariants after every operation |
| sorting | 22 | 0 | 5 algorithms x 4 list types x 60 random trials (empty, single, duplicates) against `Arrays.sort`, invariants afterwards, stability of merge and insertion sort |
| stack | 20 | 0 | LIFO behaviour, empty-stack exceptions, 9 infix conversions, error cases, evaluation |
| queue | 17 | 0 | 3 FIFO queues vs `ArrayDeque` over 3000 random operations, full/wrap-around, priority order and FIFO ties, palindromes |
| tree | 1023 | 0 | Traversals, 4000 random BST operations vs `TreeSet`, all 3 delete cases, Min/Max heap drain order, `buildHeap`, growth past initial capacity |
| graph | 21 | 0 | Overload validation, cycle detection (DAG, back edge, parallel edge, self-loop), Kruskal = Prim = reference on 200 random graphs, Dijkstra vs Bellman-Ford on 200 random graphs, negative-weight guard |
| **Total** | **1167** | **0** |  |

### Demo output checks (`algodat.demo.AllDemos`)

| Demo | Verified behaviour |
|---|---|
| `LinkedListDemo` | Circular invariants `tail.next == head` (and `head.prev == tail`) print `true` after construction and after add/insert/remove; single node points to itself; empty-list and out-of-range exceptions |
| `SortingDemo` | All 5 algorithms give `[-3, 0, 1, 2, 5, 5, 6, 9]`; circular and doubly invariants hold after sorting; empty, single, duplicate, sorted and reversed inputs all sort correctly |
| `StackDemo` | `A+B*C` gives `ABC*+`, `A^B^C` gives `ABC^^`; `(2+3)*4-5` evaluates to 15; unbalanced input rejected |
| `QueueDemo` | FIFO order for both linked queues; circular array wraps around and rejects overflow; priority order with FIFO ties; palindrome checker (`Racecar`, `A man, a plan, a canal: Panama` accepted; `hello` rejected) |
| `TreeDemo` | Traversals of the 7-node tree; BST delete of a leaf (20), one-child node (30) and two-children root (50, new root 60); heap drain gives sorted order |
| `GraphDemo` | Kruskal and Prim both give total weight 37 with 8 edges on the 9-vertex example; Dijkstra distances `0:0, 1:7, 2:9, 3:20, 4:20, 5:11` with path `[0, 2, 5, 4]` to vertex 4; DAG vs cycle, parallel-edge and self-loop detection; negative weight rejected |
| `OopDemo` | Polymorphic `describe()` on `Circle`, `Rectangle`, `Square`; invalid radius rejected |

## 5. Known Limitations and Design Decisions

- Trees store `int` values; the lists, stacks, queues and sorts are generic.
- `QuickSort`, `MergeSort`, BST deletion and graph DFS are recursive; very deep inputs (for example, quick sort on a huge already-sorted list, or a long chain in cycle detection) can exhaust the Java stack.
- `PriorityQueue.enqueue` is O(n) because it is a sorted linked list; a heap-based queue would give O(log n).
- `CircularArrayQueue` has a fixed capacity and throws when full.
- `InfixToPostfix` supports single-character operands only.
- `BubbleSort` and `SelectionSort` swap node data rather than relinking nodes, so references to individual nodes see their values change.

## 6. Packaging

```bash
# from the repository root
mkdir -p out
javac -d out $(find src -name '*.java')
rm -f out/algodat.jar                      # avoid packaging an old jar inside the new one
jar cf out/algodat.jar -C out .
jar tf out/algodat.jar | grep -c '\.jar$'    # expect 0 (no nested jar)
java -cp out/algodat.jar algodat.demo.AllDemos

# use it from another project
javac -cp path/to/algodat.jar MyProgram.java
java  -cp path/to/algodat.jar:. MyProgram       # on Windows use ';' instead of ':'
```

The jar contains only compiled classes of the `algodat.*` packages (including the demos and `SelfTest`); it has no manifest entry point, so run a class with `java -cp out/algodat.jar <main class>`.

---

[← Prev: Graph](GRAPH.md) | [Home](../README.md) | —
