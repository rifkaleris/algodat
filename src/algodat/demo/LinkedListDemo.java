package algodat.demo;

import algodat.linkedlist.Book;
import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.SinglyLinkedList;
import java.util.NoSuchElementException;

/** Demonstrates all four linked lists, their invariants, edge cases and the {@link Book} entity. */
public final class LinkedListDemo {
    private LinkedListDemo() {
    }

    public static void main(String[] args) {
        System.out.println("=== LINKED LIST DEMO ===");
        singly();
        circularSingly();
        doubly();
        circularDoubly();
        books();
        edgeCases();
    }

    private static void singly() {
        System.out.println("\n-- SinglyLinkedList --");
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>(10, 20, 30);
        list.printList();
        list.addFirst(5);
        list.insert(2, 15);
        System.out.print("after addFirst(5), insert(2,15): ");
        list.printList();
        list.set(1, 11);
        System.out.println("set(1,11) -> get(1) = " + list.get(1));
        System.out.println("remove(2) = " + list.remove(2) + ", removeLast() = " + list.removeLast());
        list.printList();
        System.out.println("length=" + list.getLength() + ", tail.next==null: " + (list.getTail().next == null));
    }

    private static void circularSingly() {
        System.out.println("\n-- CircularSinglyLinkedList --");
        CircularSinglyLinkedList<String> list = new CircularSinglyLinkedList<>("A", "B", "C");
        list.printList();
        System.out.println("constructor invariant tail.next==head: " + isCircular(list));
        list.addFirst("Z");
        list.insert(2, "M");
        list.removeLast();
        list.remove(1);
        list.printList();
        System.out.println("after operations, tail.next==head: " + isCircular(list));
        CircularSinglyLinkedList<String> one = new CircularSinglyLinkedList<>("solo");
        System.out.println("single node points to itself: " + (one.getHead().next == one.getHead()));
    }

    private static void doubly() {
        System.out.println("\n-- DoublyLinkedList --");
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>(1, 2, 3, 4, 5, 6);
        list.printList();
        list.printReverse();
        list.insert(3, 99);
        list.set(0, 100);
        System.out.println("get(1) = " + list.get(1) + " (from head), get(5) = " + list.get(5) + " (from tail)");
        System.out.println("remove(3) = " + list.remove(3) + ", removeFirst() = " + list.removeFirst());
        list.printList();
        list.printReverse();
    }

    private static void circularDoubly() {
        System.out.println("\n-- CircularDoublyLinkedList --");
        CircularDoublyLinkedList<Integer> list = new CircularDoublyLinkedList<>(1, 2, 3);
        list.printList();
        list.printReverse();
        System.out.println("constructor invariants tail.next==head && head.prev==tail: " + isCircular(list));
        list.addFirst(0);
        list.addLast(4);
        list.insert(2, 77);
        list.remove(2);
        list.removeFirst();
        list.printList();
        list.printReverse();
        System.out.println("after operations, both invariants hold: " + isCircular(list));
    }

    private static void books() {
        System.out.println("\n-- Book entity in a list --");
        DoublyLinkedList<Book> shelf = new DoublyLinkedList<>();
        shelf.addLast(new Book("Clean Code", "Robert C. Martin", 2008));
        shelf.addLast(new Book("Introduction to Algorithms", "Cormen et al.", 1990));
        shelf.addFirst(new Book("Effective Java", "Joshua Bloch", 2001));
        for (Book b : shelf) {
            System.out.println("  " + b);
        }
        System.out.println("contains Effective Java: " + shelf.contains(shelf.get(0)));
    }

    private static void edgeCases() {
        System.out.println("\n-- Edge cases --");
        LinkedList<Integer> empty = new CircularDoublyLinkedList<>();
        empty.printList();
        try {
            empty.removeFirst();
        } catch (NoSuchElementException e) {
            System.out.println("removeFirst on empty -> NoSuchElementException: " + e.getMessage());
        }
        LinkedList<Integer> list = new SinglyLinkedList<>(1, 2, 3);
        try {
            list.get(3);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(3) on length 3 -> " + e.getMessage());
        }
        list.insert(3, 4);
        System.out.println("insert at index == length appends: " + list);
        while (!list.isEmpty()) {
            list.removeLast();
        }
        System.out.println("emptied: isEmpty=" + list.isEmpty() + ", head=" + list.getHead() + ", tail=" + list.getTail());
    }

    private static boolean isCircular(CircularSinglyLinkedList<?> list) {
        return list.getTail().next == list.getHead();
    }

    private static boolean isCircular(CircularDoublyLinkedList<?> list) {
        return list.getTail().next == list.getHead()
                && ((DoubleNode<?>) list.getHead()).prev == list.getTail();
    }
}
