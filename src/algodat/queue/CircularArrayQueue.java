package algodat.queue;

import java.util.NoSuchElementException;

/**
 * Fixed-capacity queue stored in a circular array. All operations are O(1);
 * {@link #enqueue} throws {@link IllegalStateException} when the queue is full.
 */
public class CircularArrayQueue<T> implements Queue<T> {
    private final Object[] items;
    private int front;
    private int size;

    public CircularArrayQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive: " + capacity);
        }
        this.items = new Object[capacity];
    }

    @Override
    public void enqueue(T value) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full (capacity " + items.length + ")");
        }
        items[(front + size) % items.length] = value;
        size++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        T value = (T) items[front];
        items[front] = null;
        front = (front + 1) % items.length;
        size--;
        return value;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return (T) items[front];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == items.length;
    }

    @Override
    public int size() {
        return size;
    }

    public int capacity() {
        return items.length;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(items[(front + i) % items.length]);
        }
        return sb.append(']').toString();
    }
}
