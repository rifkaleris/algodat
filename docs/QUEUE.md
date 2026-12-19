| [Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | **[ Queue ]** | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md) |
|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|

---

# Queue — `algodat.queue`

A `Queue<T>` interface with three FIFO implementations, plus a priority queue built from `PriorityNode` and a sorted linked list.

## Overview

| Type | Kind | Backing structure |
|---|---|---|
| `Queue<T>` | interface (ADT) | FIFO contract: `enqueue`, `dequeue`, `peek`, `isEmpty`, `size` |
| `LinkedQueue<T>` | class | `SinglyLinkedList` (enqueue at tail, dequeue at head) |
| `DoublyLinkedQueue<T>` | class | `DoublyLinkedList` (enqueue at tail, dequeue at head) |
| `CircularArrayQueue<T>` | class | Fixed-capacity circular `Object[]` |
| `PriorityNode<T>` | class | A value with an `int` priority (lower = more urgent) |
| `PriorityQueue<T>` | class | Sorted `SinglyLinkedList<PriorityNode<T>>` |

## API Reference

| Type | Member | Description |
|---|---|---|
| `Queue<T>` | `void enqueue(T)` | Add at the back |
| `Queue<T>` | `T dequeue()` | Remove and return the front; `NoSuchElementException` if empty |
| `Queue<T>` | `T peek()` | Front element without removing; `NoSuchElementException` if empty |
| `Queue<T>` | `boolean isEmpty()`, `int size()` | State queries |
| `CircularArrayQueue<T>` | `CircularArrayQueue(int capacity)` | Capacity must be positive |
| `CircularArrayQueue<T>` | `isFull()`, `capacity()` | `enqueue` on a full queue throws `IllegalStateException` |
| `PriorityNode<T>` | `getValue()`, `getPriority()`, `compareTo` | Ordered by priority |
| `PriorityQueue<T>` | `void enqueue(T value, int priority)` | Ordered insertion; FIFO among equal priorities |
| `PriorityQueue<T>` | `T dequeue()`, `T peek()` | Highest-priority (lowest number) value |
| `PriorityQueue<T>` | `isEmpty()`, `size()`, `toString()` | State queries |

`PriorityQueue` does not implement `Queue<T>` because its `enqueue` needs a priority argument. A **lower number means higher priority**; items with equal priority are served in insertion order. The class is named `PriorityQueue` like `java.util.PriorityQueue`, so import only one of them.

## Time & Space Complexity

| Operation | LinkedQueue | DoublyLinkedQueue | CircularArrayQueue | PriorityQueue |
|---|---|---|---|---|
| `enqueue` | O(1) | O(1) | O(1) | O(n) |
| `dequeue` | O(1) | O(1) | O(1) | O(1) |
| `peek` | O(1) | O(1) | O(1) | O(1) |
| `isEmpty` / `size` | O(1) | O(1) | O(1) | O(1) |
| Space | O(n) | O(n) | O(capacity) | O(n) |

## Java Usage Example

```java
import algodat.queue.CircularArrayQueue;
import algodat.queue.LinkedQueue;
import algodat.queue.PriorityQueue;
import algodat.queue.Queue;

public class QueueExample {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedQueue<>();
        queue.enqueue("first");
        queue.enqueue("second");
        System.out.println(queue.dequeue());      // first

        CircularArrayQueue<Integer> ring = new CircularArrayQueue<>(3);
        ring.enqueue(1);
        ring.enqueue(2);
        ring.enqueue(3);
        ring.dequeue();
        ring.enqueue(4);                          // wraps around
        System.out.println(ring);                 // [2, 3, 4]

        PriorityQueue<String> tasks = new PriorityQueue<>();
        tasks.enqueue("write report", 3);
        tasks.enqueue("fix outage", 1);
        System.out.println(tasks.dequeue());      // fix outage
    }
}
```

The demo also includes a palindrome checker built from a `LinkedStack` and a `LinkedQueue` (`QueueDemo.isPalindrome`), ignoring case and non-alphanumeric characters.

## Run the Demo

```bash
# compile once (see README Quick Start), then:
java -cp out algodat.demo.QueueDemo
# or from the packaged jar:
java -cp out/algodat.jar algodat.demo.QueueDemo
```

---

[← Prev: Stack](STACK.md) | [Home](../README.md) | [Next: Tree →](TREE.md)
