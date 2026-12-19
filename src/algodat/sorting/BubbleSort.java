package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/** Bubble sort on any {@link LinkedList}. Swaps node data. O(n^2) time, O(1) space, stable. */
public final class BubbleSort {
    private BubbleSort() {
    }

    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        Node<T> first = ListSupport.detach(list);
        if (first != null && first.next != null) {
            boolean swapped;
            Node<T> end = null;
            do {
                swapped = false;
                Node<T> current = first;
                while (current.next != end) {
                    if (current.data.compareTo(current.next.data) > 0) {
                        T tmp = current.data;
                        current.data = current.next.data;
                        current.next.data = tmp;
                        swapped = true;
                    }
                    current = current.next;
                }
                end = current;
            } while (swapped);
        }
        ListSupport.attach(list, first);
    }
}
