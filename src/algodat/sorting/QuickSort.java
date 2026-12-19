package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Quick sort on any {@link LinkedList} using a three-way partition around the head value
 * (less / equal / greater), which handles duplicates well.
 * O(n log n) average, O(n^2) worst case (e.g. already sorted input), stable.
 */
public final class QuickSort {
    private QuickSort() {
    }

    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        Node<T> first = ListSupport.detach(list);
        ListSupport.attach(list, quickSort(first));
    }

    private static <T extends Comparable<? super T>> Node<T> quickSort(Node<T> head) {
        if (head == null || head.next == null) {
            return head;
        }
        T pivot = head.data;
        Node<T> lessHead = new Node<>(null);
        Node<T> equalHead = new Node<>(null);
        Node<T> greaterHead = new Node<>(null);
        Node<T> less = lessHead;
        Node<T> equal = equalHead;
        Node<T> greater = greaterHead;

        Node<T> current = head;
        while (current != null) {
            Node<T> next = current.next;
            current.next = null;
            int cmp = current.data.compareTo(pivot);
            if (cmp < 0) {
                less.next = current;
                less = current;
            } else if (cmp == 0) {
                equal.next = current;
                equal = current;
            } else {
                greater.next = current;
                greater = current;
            }
            current = next;
        }

        Node<T> sortedLess = quickSort(lessHead.next);
        Node<T> sortedGreater = quickSort(greaterHead.next);
        equal.next = sortedGreater;
        if (sortedLess == null) {
            return equalHead.next;
        }
        ListSupport.lastOf(sortedLess).next = equalHead.next;
        return sortedLess;
    }
}
