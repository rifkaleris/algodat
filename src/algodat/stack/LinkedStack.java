package algodat.stack;

import algodat.linkedlist.SinglyLinkedList;
import java.util.EmptyStackException;

/**
 * Stack backed by a {@link SinglyLinkedList} (composition): the top of the stack is the list's head,
 * so push and pop are O(1).
 *
 * @param <T> element type
 */
public class LinkedStack<T> implements Stack<T> {
    private final SinglyLinkedList<T> list = new SinglyLinkedList<>();

    @Override
    public void push(T value) {
        list.addFirst(value);
    }

    @Override
    public T pop() {
        if (list.isEmpty()) {
            throw new EmptyStackException();
        }
        return list.removeFirst();
    }

    @Override
    public T peek() {
        if (list.isEmpty()) {
            throw new EmptyStackException();
        }
        return list.get(0);
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public int size() {
        return list.getLength();
    }

    public void clear() {
        list.clear();
    }

    /** Top element first. */
    @Override
    public String toString() {
        return list.toString();
    }
}
