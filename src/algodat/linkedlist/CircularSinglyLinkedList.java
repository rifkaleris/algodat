package algodat.linkedlist;

/**
 * Circular singly linked list. Invariant maintained by every constructor and operation:
 * {@code tail.next == head} (when the list is non-empty).
 *
 * @param <T> element type
 */
public class CircularSinglyLinkedList<T> extends SinglyLinkedList<T> {

    public CircularSinglyLinkedList() {
        super();
    }

    @SafeVarargs
    @SuppressWarnings("this-escape")
    public CircularSinglyLinkedList(T... items) {
        super();
        for (T item : items) {
            addLast(item);
        }
    }

    @Override
    protected void link() {
        if (tail != null) {
            tail.next = head;
        }
    }

    /** Traverses with a do-while loop because the list has no null terminator. */
    @Override
    public void printList() {
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        StringBuilder sb = new StringBuilder();
        Node<T> current = head;
        do {
            sb.append(current.data).append(" -> ");
            current = current.next;
        } while (current != head);
        System.out.println(sb.append("(back to head)"));
    }
}
