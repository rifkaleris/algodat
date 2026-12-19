package algodat.queue;

import algodat.linkedlist.DoublyLinkedList;
import java.util.NoSuchElementException;

/** Queue backed by a {@link DoublyLinkedList}: enqueue at the tail, dequeue at the head, both O(1). */
public class DoublyLinkedQueue<T> implements Queue<T> {
    private final DoublyLinkedList<T> list = new DoublyLinkedList<>();

    @Override
    public void enqueue(T value) {
        list.addLast(value);
    }

    @Override
    public T dequeue() {
        if (list.isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return list.removeFirst();
    }

    @Override
    public T peek() {
        if (list.isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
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

    /** Front element first. */
    @Override
    public String toString() {
        return list.toString();
    }
}
