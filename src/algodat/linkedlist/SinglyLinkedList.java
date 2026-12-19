package algodat.linkedlist;

/**
 * Singly linked list with head and tail pointers.
 * <p>
 * Every structural operation ends by calling {@link #link()}, which restores the list's
 * boundary invariant ({@code tail.next == null}). {@link CircularSinglyLinkedList} overrides
 * that single hook to maintain {@code tail.next == head} instead.
 *
 * @param <T> element type
 */
public class SinglyLinkedList<T> extends LinkedList<T> {

    public SinglyLinkedList() {
    }

    @SafeVarargs
    @SuppressWarnings("this-escape")
    public SinglyLinkedList(T... items) {
        for (T item : items) {
            addLast(item);
        }
    }

    /** Restores the boundary invariant after any structural change. */
    protected void link() {
        if (tail != null) {
            tail.next = null;
        }
    }

    protected Node<T> nodeAt(int index) {
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    /** O(1). */
    @Override
    public void addFirst(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            node.next = head;
            head = node;
        }
        length++;
        link();
    }

    /** O(1). */
    @Override
    public void addLast(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        length++;
        link();
    }

    /** O(n). */
    @Override
    public void insert(int index, T value) {
        checkPosition(index);
        if (index == 0) {
            addFirst(value);
        } else if (index == length) {
            addLast(value);
        } else {
            Node<T> before = nodeAt(index - 1);
            Node<T> node = new Node<>(value);
            node.next = before.next;
            before.next = node;
            length++;
        }
    }

    /** O(1). */
    @Override
    public T removeFirst() {
        checkNotEmpty();
        T value = head.data;
        if (length == 1) {
            clear();
        } else {
            head = head.next;
            length--;
            link();
        }
        return value;
    }

    /** O(n): the predecessor of the tail must be found by traversal. */
    @Override
    public T removeLast() {
        checkNotEmpty();
        T value = tail.data;
        if (length == 1) {
            clear();
        } else {
            tail = nodeAt(length - 2);
            length--;
            link();
        }
        return value;
    }

    /** O(n). */
    @Override
    public T remove(int index) {
        checkIndex(index);
        if (index == 0) {
            return removeFirst();
        }
        if (index == length - 1) {
            return removeLast();
        }
        Node<T> before = nodeAt(index - 1);
        T value = before.next.data;
        before.next = before.next.next;
        length--;
        return value;
    }

    /** O(n). */
    @Override
    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).data;
    }

    /** O(n). */
    @Override
    public void set(int index, T value) {
        checkIndex(index);
        nodeAt(index).data = value;
    }

    @Override
    public void printList() {
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Node<T> cur = head; cur != null; cur = cur.next) {
            sb.append(cur.data).append(" -> ");
        }
        System.out.println(sb.append("null"));
    }

    @Override
    public void rebuildLinks() {
        if (head == null) {
            tail = null;
            length = 0;
            return;
        }
        int count = 1;
        Node<T> current = head;
        while (current.next != null) {
            current = current.next;
            count++;
        }
        tail = current;
        length = count;
        link();
    }
}
