| [Home](../README.md) | [Linked List](LINKED_LIST.md) | **[ Sorting ]** | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md) |
|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|

---

# Sorting — `algodat.sorting`

Five classic sorting algorithms that sort **any** `algodat.linkedlist.LinkedList<T>` (singly, doubly, circular singly or circular doubly) in place, for any `T extends Comparable<? super T>`.

## Overview

| Class | Technique | Relinks nodes? | Stable |
|---|---|---|---|
| `BubbleSort` | Repeated adjacent swaps with early exit | No, swaps data | Yes |
| `SelectionSort` | Select the minimum of the unsorted part | No, swaps data | No |
| `InsertionSort` | Insert each node into a sorted chain | Yes | Yes |
| `MergeSort` | Split at the middle (slow/fast pointers), merge | Yes | Yes |
| `QuickSort` | Three-way partition around the head value | Yes | Yes |

**How it works across list types**

1. `ListSupport.detach(list)` breaks any circular link (`tail.next = null`) so the list is a plain chain.
2. The algorithm sorts the chain (swapping data, or relinking `next` pointers).
3. `ListSupport.attach(list, head)` calls `setHead`, `setTail` and `rebuildLinks()`, which restores `prev` pointers, circular links and `length`.

Because of this, the same `sort` method works for all four list types and the list invariants hold afterwards.

## API Reference

| Class | Method | Description |
|---|---|---|
| `BubbleSort` | `static <T extends Comparable<? super T>> void sort(LinkedList<T> list)` | Sorts the list ascending in place |
| `SelectionSort` | same signature | Sorts the list ascending in place |
| `InsertionSort` | same signature | Sorts the list ascending in place |
| `MergeSort` | same signature | Sorts the list ascending in place |
| `QuickSort` | same signature | Sorts the list ascending in place |

## Time & Space Complexity

| Algorithm | Best | Average | Worst | Extra space | Stable |
|---|---|---|---|---|---|
| `BubbleSort` | O(n) | O(n²) | O(n²) | O(1) | Yes |
| `SelectionSort` | O(n²) | O(n²) | O(n²) | O(1) | No |
| `InsertionSort` | O(n) | O(n²) | O(n²) | O(1) | Yes |
| `MergeSort` | O(n log n) | O(n log n) | O(n log n) | O(log n) stack | Yes |
| `QuickSort` | O(n log n) | O(n log n) | O(n²) | O(log n) avg, O(n) worst stack | Yes |

Notes: insertion sort on a singly linked list must walk to the insertion point, so its best case is O(n) only for descending input (each element becomes the new head); ascending input costs O(n²). Quick sort and merge sort are recursive; quick sort's recursion depth is O(n) in its worst case.

## Java Usage Example

```java
import algodat.linkedlist.Book;
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.SinglyLinkedList;
import algodat.sorting.MergeSort;
import algodat.sorting.QuickSort;

public class SortingExample {
    public static void main(String[] args) {
        SinglyLinkedList<Integer> numbers = new SinglyLinkedList<>(5, 2, 9, 1, 5);
        MergeSort.sort(numbers);
        System.out.println(numbers);              // [1, 2, 5, 5, 9]

        // works on circular lists too; the circular link is restored afterwards
        CircularSinglyLinkedList<String> ring = new CircularSinglyLinkedList<>("pear", "apple", "fig");
        QuickSort.sort(ring);
        System.out.println(ring);                 // [apple, fig, pear]
        System.out.println(ring.getTail().next == ring.getHead());   // true

        DoublyLinkedList<Book> shelf = new DoublyLinkedList<>();
        shelf.addLast(new Book("Refactoring", "Martin Fowler", 1999));
        shelf.addLast(new Book("Algorithms", "Robert Sedgewick", 1983));
        MergeSort.sort(shelf);                    // ordered by Book.compareTo (title)
        System.out.println(shelf.get(0));         // "Algorithms" by Robert Sedgewick (1983)
    }
}
```

## Run the Demo

```bash
# compile once (see README Quick Start), then:
java -cp out algodat.demo.SortingDemo
# or from the packaged jar:
java -cp out/algodat.jar algodat.demo.SortingDemo
```

---

[← Prev: Linked List](LINKED_LIST.md) | [Home](../README.md) | [Next: Stack →](STACK.md)
