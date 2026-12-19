package algodat.demo;

import algodat.linkedlist.Book;
import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.SinglyLinkedList;
import algodat.sorting.BubbleSort;
import algodat.sorting.InsertionSort;
import algodat.sorting.MergeSort;
import algodat.sorting.QuickSort;
import algodat.sorting.SelectionSort;
import java.util.List;
import java.util.function.Consumer;

/** Runs every sorting algorithm on every kind of list and checks the result. */
public final class SortingDemo {
    private SortingDemo() {
    }

    public static void main(String[] args) {
        System.out.println("=== SORTING DEMO ===");
        Integer[] data = {5, 2, 9, 1, 5, 6, 0, -3};
        String[] names = {"BubbleSort", "SelectionSort", "InsertionSort", "MergeSort", "QuickSort"};
        List<Consumer<LinkedList<Integer>>> sorts = List.of(
                BubbleSort::sort, SelectionSort::sort, InsertionSort::sort, MergeSort::sort, QuickSort::sort);

        System.out.println("\nInput: " + new SinglyLinkedList<>(data));
        for (int i = 0; i < sorts.size(); i++) {
            SinglyLinkedList<Integer> list = new SinglyLinkedList<>(data);
            sorts.get(i).accept(list);
            System.out.printf("  %-14s -> %s  sorted=%b%n", names[i], list, isSorted(list));
        }

        System.out.println("\nSame algorithms on the other list types (invariants checked after sorting):");
        for (int i = 0; i < sorts.size(); i++) {
            CircularSinglyLinkedList<Integer> cs = new CircularSinglyLinkedList<>(data);
            DoublyLinkedList<Integer> d = new DoublyLinkedList<>(data);
            CircularDoublyLinkedList<Integer> cd = new CircularDoublyLinkedList<>(data);
            sorts.get(i).accept(cs);
            sorts.get(i).accept(d);
            sorts.get(i).accept(cd);
            boolean ok = isSorted(cs) && cs.getTail().next == cs.getHead()
                    && isSorted(d) && ((DoubleNode<Integer>) d.getHead()).prev == null && d.getTail().next == null
                    && isSorted(cd) && cd.getTail().next == cd.getHead()
                    && ((DoubleNode<Integer>) cd.getHead()).prev == cd.getTail();
            System.out.printf("  %-14s circular-singly/doubly/circular-doubly OK: %b%n", names[i], ok);
        }

        System.out.println("\nEdge cases (empty, single element, duplicates, already sorted, reversed):");
        Integer[][] cases = {{}, {7}, {3, 3, 3}, {1, 2, 3, 4}, {4, 3, 2, 1}};
        for (Integer[] c : cases) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sorts.size(); i++) {
                SinglyLinkedList<Integer> list = new SinglyLinkedList<>(c);
                sorts.get(i).accept(list);
                sb.append(isSorted(list) && list.getLength() == c.length ? "ok " : "FAIL ");
            }
            System.out.println("  " + new SinglyLinkedList<>(c) + " -> " + sb.toString().trim());
        }

        System.out.println("\nSorting Book objects by title:");
        DoublyLinkedList<Book> shelf = new DoublyLinkedList<>();
        shelf.addLast(new Book("Refactoring", "Martin Fowler", 1999));
        shelf.addLast(new Book("Clean Code", "Robert C. Martin", 2008));
        shelf.addLast(new Book("Algorithms", "Robert Sedgewick", 1983));
        MergeSort.sort(shelf);
        for (Book b : shelf) {
            System.out.println("  " + b);
        }
    }

    private static boolean isSorted(LinkedList<Integer> list) {
        Integer previous = null;
        for (Integer x : list) {
            if (previous != null && previous > x) {
                return false;
            }
            previous = x;
        }
        return true;
    }
}
