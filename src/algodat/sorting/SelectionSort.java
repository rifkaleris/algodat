package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/** Selection sort on any {@link LinkedList}. Swaps node data. O(n^2) time, O(1) space, not stable. */
public final class SelectionSort {
    private SelectionSort() {
    }

    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        Node<T> first = ListSupport.detach(list);
        for (Node<T> i = first; i != null; i = i.next) {
            Node<T> min = i;
            for (Node<T> j = i.next; j != null; j = j.next) {
                if (j.data.compareTo(min.data) < 0) {
                    min = j;
                }
            }
            if (min != i) {
                T tmp = i.data;
                i.data = min.data;
                min.data = tmp;
            }
        }
        ListSupport.attach(list, first);
    }
}
