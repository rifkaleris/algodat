package algodat.linkedlist;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Abstract Data Type shared by every linked list in Algodat.
 * Holds {@code head}, {@code tail} and {@code length}; subclasses implement the CRUD operations.
 *
 * @param <T> element type
 */
public abstract class LinkedList<T> implements Iterable<T> {
    protected Node<T> head;
    protected Node<T> tail;
    protected int length;

    public Node<T> getHead() {
        return head;
    }

    public void setHead(Node<T> head) {
        this.head = head;
    }

    public Node<T> getTail() {
        return tail;
    }

    public void setTail(Node<T> tail) {
        this.tail = tail;
    }

    public int getLength() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    // ---- CRUD operations -------------------------------------------------------------------
    public abstract void addFirst(T value);

    public abstract void addLast(T value);

    /** Inserts {@code value} so that it ends up at {@code index} (0..length). */
    public abstract void insert(int index, T value);

    public abstract T removeFirst();

    public abstract T removeLast();

    /** Removes and returns the element at {@code index} (0..length-1). */
    public abstract T remove(int index);

    public abstract T get(int index);

    public abstract void set(int index, T value);

    public abstract void printList();

    /**
     * Recomputes {@code tail}, {@code length} and every structural invariant (prev links,
     * circular links) from the {@code next} chain starting at {@code head}.
     * The chain must be <em>detached</em> (last node's {@code next == null}); sorting
     * algorithms detach the list, relink nodes, then call this.
     */
    public abstract void rebuildLinks();

    // ---- shared helpers --------------------------------------------------------------------
    public boolean contains(T value) {
        for (T item : this) {
            if (Objects.equals(item, value)) {
                return true;
            }
        }
        return false;
    }

    public void clear() {
        head = null;
        tail = null;
        length = 0;
    }

    protected void checkIndex(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Length: " + length);
        }
    }

    protected void checkPosition(int index) {
        if (index < 0 || index > length) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Length: " + length);
        }
    }

    protected void checkNotEmpty() {
        if (length == 0) {
            throw new NoSuchElementException("List is empty");
        }
    }

    /** Iterates exactly {@code length} nodes, so it is safe for circular lists too. */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> current = head;
            private int seen = 0;

            @Override
            public boolean hasNext() {
                return seen < length;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T value = current.data;
                current = current.next;
                seen++;
                return value;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (T item : this) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(item);
            first = false;
        }
        return sb.append(']').toString();
    }
}
