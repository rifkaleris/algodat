| [Home](../README.md) | **[ Linked List ]** | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md) |
|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|

---

# Linked List — `algodat.linkedlist`

Four linked-list implementations that share one abstract ADT, `LinkedList<T>`, plus the node classes and a sample `Book` entity.

## Overview

| Class | Kind | Description |
|---|---|---|
| `Node<T>` | class | Singly linked node: `data`, `next` |
| `DoubleNode<T>` | class | Extends `Node<T>` with `prev` |
| `LinkedList<T>` | abstract ADT | `head`, `tail`, `length`, getters/setters, CRUD contract, iterator |
| `SinglyLinkedList<T>` | class | Null-terminated, head + tail pointers |
| `CircularSinglyLinkedList<T>` | class | Keeps `tail.next == head` |
| `DoublyLinkedList<T>` | class | `DoubleNode` based, O(1) at both ends, bidirectional indexing |
| `CircularDoublyLinkedList<T>` | class | Keeps `tail.next == head` and `head.prev == tail` |
| `Book` | entity | Sample model class, ordered by title then year |

**Design notes**

- All four lists are generic (`<T>`), iterable (`for (T x : list)`), and keep `head`, `tail` and `length`.
- `SinglyLinkedList` and `DoublyLinkedList` end every structural operation with a protected hook `link()`. The circular variants override only that hook (`tail.next = head`, and `head.prev = tail` for the doubly variant), so the circular invariants hold after *every* constructor and operation.
- Circular lists are traversed with `do-while` loops (`printList`, `printReverse`) because there is no `null` terminator. The inherited iterator counts `length` nodes, so it is safe on circular lists too.
- `rebuildLinks()` re-derives `tail`, `length`, `prev` pointers and circular links from the `next` chain. The sorting package uses it after relinking nodes.

## API Reference

| Class | Member | Description |
|---|---|---|
| `LinkedList<T>` | `getHead()` / `setHead(Node<T>)` | Access / replace the head node |
| `LinkedList<T>` | `getTail()` / `setTail(Node<T>)` | Access / replace the tail node |
| `LinkedList<T>` | `getLength()`, `isEmpty()` | Element count, emptiness |
| `LinkedList<T>` | `addFirst(T)`, `addLast(T)` | Insert at either end |
| `LinkedList<T>` | `insert(int index, T)` | Insert so the value ends up at `index` (0..length) |
| `LinkedList<T>` | `removeFirst()`, `removeLast()`, `remove(int)` | Remove and return an element; `NoSuchElementException` if empty, `IndexOutOfBoundsException` for a bad index |
| `LinkedList<T>` | `get(int)`, `set(int, T)` | Read / overwrite by index |
| `LinkedList<T>` | `contains(T)`, `clear()` | Membership test, empty the list |
| `LinkedList<T>` | `printList()` | Print the list to standard output |
| `LinkedList<T>` | `rebuildLinks()` | Recompute tail, length and all link invariants from the `next` chain (used after sorting) |
| `LinkedList<T>` | `iterator()`, `toString()` | `for-each` support (safe on circular lists), `[a, b, c]` format |
| `DoublyLinkedList<T>` | `printReverse()` | Print tail to head via `prev` links |
| `CircularSinglyLinkedList<T>` | constructors | `()` and `(T... items)`; invariant holds from construction |
| `CircularDoublyLinkedList<T>` | constructors | `()` and `(T... items)`; both invariants hold from construction |
| `Book` | `getTitle()`, `getAuthor()`, `getYear()`, `compareTo` | Sample entity |

## Time & Space Complexity

| Operation | Singly | Circular Singly | Doubly | Circular Doubly |
|---|---|---|---|---|
| `addFirst` | O(1) | O(1) | O(1) | O(1) |
| `addLast` | O(1) | O(1) | O(1) | O(1) |
| `insert(i, v)` | O(n) | O(n) | O(n/2) | O(n/2) |
| `removeFirst` | O(1) | O(1) | O(1) | O(1) |
| `removeLast` | O(n) | O(n) | O(1) | O(1) |
| `remove(i)` | O(n) | O(n) | O(n/2) | O(n/2) |
| `get(i)` / `set(i, v)` | O(n) | O(n) | O(n/2) | O(n/2) |
| `contains`, `printList`, `iterator` (full pass) | O(n) | O(n) | O(n) | O(n) |
| `printReverse` | n/a | n/a | O(n) | O(n) |
| Space | O(n) | O(n) | O(n) | O(n) |

Space: O(n) for n elements (one node per element); every operation uses O(1) extra space.

## Java Usage Example

```java
import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.SinglyLinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        SinglyLinkedList<String> list = new SinglyLinkedList<>("b", "c");
        list.addFirst("a");
        list.insert(3, "d");
        list.set(1, "B");
        System.out.println(list);                 // [a, B, c, d]
        System.out.println(list.removeLast());    // d

        DoublyLinkedList<Integer> doubly = new DoublyLinkedList<>(1, 2, 3);
        doubly.printList();                       // null <- 1 <-> 2 <-> 3 -> null
        doubly.printReverse();                    // null <- 3 <-> 2 <-> 1 -> null

        CircularDoublyLinkedList<Integer> ring = new CircularDoublyLinkedList<>(1, 2, 3);
        boolean ok = ring.getTail().next == ring.getHead()
                && ((DoubleNode<Integer>) ring.getHead()).prev == ring.getTail();
        System.out.println(ok);                   // true
    }
}
```

## Run the Demo

```bash
# compile once (see README Quick Start), then:
java -cp out algodat.demo.LinkedListDemo
# or from the packaged jar:
java -cp out/algodat.jar algodat.demo.LinkedListDemo
```

---

[← Prev: Home](../README.md) | [Home](../README.md) | [Next: Sorting →](SORTING.md)
