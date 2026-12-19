package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/** Package-private helpers shared by all sorting algorithms. */
final class ListSupport {
    private ListSupport() {
    }

    /** Breaks any circular link so the list becomes a plain null-terminated chain; returns the head. */
    static <T> Node<T> detach(LinkedList<T> list) {
        Node<T> tail = list.getTail();
        if (tail != null) {
            tail.next = null;
        }
        return list.getHead();
    }

    /**
     * Installs the sorted chain as the list's head/tail, then lets the list restore its own
     * invariants (prev pointers, circular links, length).
     */
    static <T> void attach(LinkedList<T> list, Node<T> head) {
        list.setHead(head);
        Node<T> last = head;
        if (last != null) {
            while (last.next != null) {
                last = last.next;
            }
        }
        list.setTail(last);
        list.rebuildLinks();
    }

    static <T> Node<T> lastOf(Node<T> node) {
        while (node.next != null) {
            node = node.next;
        }
        return node;
    }
}
