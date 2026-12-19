package algodat.linkedlist;

/**
 * Doubly linked list built from {@link DoubleNode}s.
 * Head/tail operations are O(1); indexed operations walk from the nearer end (O(n/2)).
 * <p>
 * Like {@link SinglyLinkedList}, every operation ends with {@link #link()};
 * {@link CircularDoublyLinkedList} overrides it to keep both {@code tail.next == head}
 * and {@code head.prev == tail}.
 *
 * @param <T> element type
 */
public class DoublyLinkedList<T> extends LinkedList<T> {

    public DoublyLinkedList() {
    }

    @SafeVarargs
    @SuppressWarnings("this-escape")
    public DoublyLinkedList(T... items) {
        for (T item : items) {
            addLast(item);
        }
    }

    protected DoubleNode<T> first() {
        return (DoubleNode<T>) head;
    }

    protected DoubleNode<T> last() {
        return (DoubleNode<T>) tail;
    }

    protected DoubleNode<T> after(DoubleNode<T> node) {
        return (DoubleNode<T>) node.next;
    }

    /** Restores the boundary invariant: {@code head.prev == null} and {@code tail.next == null}. */
    protected void link() {
        if (head != null) {
            first().prev = null;
            tail.next = null;
        }
    }

    /** Walks from whichever end is closer: O(n/2). */
    protected DoubleNode<T> nodeAt(int index) {
        DoubleNode<T> current;
        if (index < length / 2) {
            current = first();
            for (int i = 0; i < index; i++) {
                current = after(current);
            }
        } else {
            current = last();
            for (int i = length - 1; i > index; i--) {
                current = current.prev;
            }
        }
        return current;
    }

    /** O(1). */
    @Override
    public void addFirst(T value) {
        DoubleNode<T> node = new DoubleNode<>(value);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            node.next = head;
            first().prev = node;
            head = node;
        }
        length++;
        link();
    }

    /** O(1). */
    @Override
    public void addLast(T value) {
        DoubleNode<T> node = new DoubleNode<>(value);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            node.prev = last();
            tail = node;
        }
        length++;
        link();
    }

    /** O(n/2). */
    @Override
    public void insert(int index, T value) {
        checkPosition(index);
        if (index == 0) {
            addFirst(value);
        } else if (index == length) {
            addLast(value);
        } else {
            DoubleNode<T> current = nodeAt(index);
            DoubleNode<T> node = new DoubleNode<>(value);
            node.prev = current.prev;
            node.next = current;
            current.prev.next = node;
            current.prev = node;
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

    /** O(1) thanks to the {@code prev} pointer. */
    @Override
    public T removeLast() {
        checkNotEmpty();
        T value = tail.data;
        if (length == 1) {
            clear();
        } else {
            tail = last().prev;
            length--;
            link();
        }
        return value;
    }

    /** O(n/2). */
    @Override
    public T remove(int index) {
        checkIndex(index);
        if (index == 0) {
            return removeFirst();
        }
        if (index == length - 1) {
            return removeLast();
        }
        DoubleNode<T> current = nodeAt(index);
        current.prev.next = current.next;
        after(current).prev = current.prev;
        length--;
        return current.data;
    }

    /** O(n/2). */
    @Override
    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).data;
    }

    /** O(n/2). */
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
        StringBuilder sb = new StringBuilder("null <- ");
        for (DoubleNode<T> cur = first(); cur != null; cur = after(cur)) {
            sb.append(cur.data);
            sb.append(cur.next != null ? " <-> " : " -> null");
        }
        System.out.println(sb);
    }

    /** Prints tail-to-head using the {@code prev} links. */
    public void printReverse() {
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        StringBuilder sb = new StringBuilder("null <- ");
        for (DoubleNode<T> cur = last(); cur != null; cur = cur.prev) {
            sb.append(cur.data);
            sb.append(cur.prev != null ? " <-> " : " -> null");
        }
        System.out.println(sb);
    }

    @Override
    public void rebuildLinks() {
        if (head == null) {
            tail = null;
            length = 0;
            return;
        }
        int count = 1;
        DoubleNode<T> current = first();
        current.prev = null;
        while (current.next != null) {
            DoubleNode<T> next = after(current);
            next.prev = current;
            current = next;
            count++;
        }
        tail = current;
        length = count;
        link();
    }
}
