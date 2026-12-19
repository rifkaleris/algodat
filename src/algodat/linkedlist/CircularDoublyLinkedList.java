package algodat.linkedlist;

/**
 * Circular doubly linked list. Invariants maintained by every constructor and operation
 * (when non-empty): {@code tail.next == head} and {@code head.prev == tail}.
 *
 * @param <T> element type
 */
public class CircularDoublyLinkedList<T> extends DoublyLinkedList<T> {

    public CircularDoublyLinkedList() {
        super();
    }

    @SafeVarargs
    @SuppressWarnings("this-escape")
    public CircularDoublyLinkedList(T... items) {
        super();
        for (T item : items) {
            addLast(item);
        }
    }

    @Override
    protected void link() {
        if (head != null) {
            tail.next = head;
            first().prev = last();
        }
    }

    @Override
    public void printList() {
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        StringBuilder sb = new StringBuilder();
        DoubleNode<T> current = first();
        do {
            sb.append(current.data).append(" <-> ");
            current = after(current);
        } while (current != head);
        System.out.println(sb.append("(back to head)"));
    }

    @Override
    public void printReverse() {
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        StringBuilder sb = new StringBuilder();
        DoubleNode<T> current = last();
        do {
            sb.append(current.data).append(" <-> ");
            current = current.prev;
        } while (current != tail);
        System.out.println(sb.append("(back to tail)"));
    }
}
