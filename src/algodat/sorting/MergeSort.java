package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/** Merge sort on any {@link LinkedList}. Relinks nodes. O(n log n) time, O(log n) stack, stable. */
public final class MergeSort {
    private MergeSort() {
    }

    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        Node<T> first = ListSupport.detach(list);
        ListSupport.attach(list, mergeSort(first));
    }

    private static <T extends Comparable<? super T>> Node<T> mergeSort(Node<T> head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node<T> slow = head;
        Node<T> fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node<T> second = slow.next;
        slow.next = null;
        return merge(mergeSort(head), mergeSort(second));
    }

    private static <T extends Comparable<? super T>> Node<T> merge(Node<T> a, Node<T> b) {
        Node<T> dummy = new Node<>(null);
        Node<T> tail = dummy;
        while (a != null && b != null) {
            if (a.data.compareTo(b.data) <= 0) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b;
        return dummy.next;
    }
}
