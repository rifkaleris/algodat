package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/** Insertion sort on any {@link LinkedList}. Relinks nodes. O(n^2) time, O(1) space, stable. */
public final class InsertionSort {
    private InsertionSort() {
    }

    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        Node<T> current = ListSupport.detach(list);
        Node<T> sorted = null;
        while (current != null) {
            Node<T> next = current.next;
            if (sorted == null || current.data.compareTo(sorted.data) < 0) {
                current.next = sorted;
                sorted = current;
            } else {
                Node<T> p = sorted;
                while (p.next != null && p.next.data.compareTo(current.data) <= 0) {
                    p = p.next;
                }
                current.next = p.next;
                p.next = current;
            }
            current = next;
        }
        ListSupport.attach(list, sorted);
    }
}
