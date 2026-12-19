| [Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | **[ Tree ]** | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md) |
|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|

---

# Tree — `algodat.tree`

A level-order binary tree, a binary search tree with full deletion, and a configurable Min/Max heap on a dynamic `int[]`. Trees store `int` values.

## Overview

| Class | Description |
|---|---|
| `TreeNode` | Node with `int data`, `left`, `right` |
| `BinaryTree` | Level-order insert (keeps the tree complete) and the four traversals |
| `BinarySearchTree` | Extends `BinaryTree`; ordered insert, search, min/max, delete (leaf / one child / two children) |
| `HeapTree` | Min-Heap or Max-Heap on a dynamic `int[]`; insert, peek, extract, O(n) `buildHeap`, traversals |

## API Reference

| Class | Member | Description |
|---|---|---|
| `BinaryTree` | `boolean insert(int)` | Level-order insert at the first free slot |
| `BinaryTree` | `preorder()`, `inorder()`, `postorder()`, `levelOrder()` | Traversals returning `List<Integer>` |
| `BinaryTree` | `height()`, `size()`, `isEmpty()`, `getRoot()`, `printTraversals()` | Height in edges (empty tree = -1) |
| `BinarySearchTree` | `boolean insert(int)` | Ordered insert; returns `false` for a duplicate |
| `BinarySearchTree` | `boolean search(int)` | Membership test |
| `BinarySearchTree` | `int findMin()`, `int findMax()` | `NoSuchElementException` on an empty tree |
| `BinarySearchTree` | `boolean delete(int)` | Handles leaf, one-child and two-children nodes; `false` if absent |
| `HeapTree` | `HeapTree(boolean minHeap)`, `minHeap()`, `maxHeap()` | Choose heap order |
| `HeapTree` | `void insert(int)` | Sift up; array doubles when full |
| `HeapTree` | `int peek()` | Root without removing; `NoSuchElementException` if empty |
| `HeapTree` | `int extractRoot()` | Remove and return the min (Min-Heap) or max (Max-Heap) |
| `HeapTree` | `void buildHeap(int[])` | Replace contents using bottom-up heapify, O(n) |
| `HeapTree` | `preorder()`, `inorder()`, `postorder()`, `levelOrder()`, `toArray()` | Traversals and array snapshot |
| `HeapTree` | `size()`, `isEmpty()`, `isMinHeap()`, `printTraversals()` | State and printing |

**BST deletion cases.** `delete(v)` handles a leaf (remove it), a node with one child (replace it by that child) and a node with two children (copy the in-order successor, the minimum of the right subtree, into the node, then delete that successor). `insert` rejects duplicates and returns `false`.

**Heap layout.** Children of index `i` are `2i+1` and `2i+2`; the parent is `(i-1)/2`. The level-order traversal of a heap is simply its array order.

## Time & Space Complexity

| Operation | BinaryTree | BinarySearchTree | HeapTree |
|---|---|---|---|
| `insert` | O(n) | O(h) | O(log n) |
| `search` | n/a | O(h) | n/a |
| `findMin` / `findMax` | n/a | O(h) | n/a |
| `delete` | n/a | O(h) | n/a |
| `peek` | n/a | n/a | O(1) |
| `extractRoot` | n/a | n/a | O(log n) |
| `buildHeap` | n/a | n/a | O(n) |
| Four traversals | O(n) | O(n) | O(n) |
| `height` | O(n) | O(n) | n/a |
| Space | O(n) | O(n) | O(n) |

`h` is the tree height: O(log n) for a balanced BST, O(n) for a degenerate one (for example, inserting sorted values). Recursive traversals use O(h) stack space.

## Java Usage Example

```java
import algodat.tree.BinarySearchTree;
import algodat.tree.BinaryTree;
import algodat.tree.HeapTree;

public class TreeExample {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        for (int i = 1; i <= 7; i++) {
            tree.insert(i);
        }
        System.out.println(tree.preorder());      // [1, 2, 4, 5, 3, 6, 7]

        BinarySearchTree bst = new BinarySearchTree();
        for (int v : new int[] {50, 30, 70, 20, 40, 60, 80}) {
            bst.insert(v);
        }
        bst.delete(50);                           // node with two children
        System.out.println(bst.inorder());        // [20, 30, 40, 60, 70, 80]
        System.out.println(bst.getRoot());        // 60

        HeapTree heap = HeapTree.minHeap();
        heap.buildHeap(new int[] {9, 4, 7, 1});
        System.out.println(heap.extractRoot());   // 1
        System.out.println(heap.peek());          // 4
    }
}
```

## Run the Demo

```bash
# compile once (see README Quick Start), then:
java -cp out algodat.demo.TreeDemo
# or from the packaged jar:
java -cp out/algodat.jar algodat.demo.TreeDemo
```

---

[← Prev: Queue](QUEUE.md) | [Home](../README.md) | [Next: Graph →](GRAPH.md)
