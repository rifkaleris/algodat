package algodat.queue;

/**
 * Queue ADT (FIFO).
 *
 * @param <T> element type
 */
public interface Queue<T> {
    void enqueue(T value);

    /** Removes and returns the front element; throws {@link java.util.NoSuchElementException} if empty. */
    T dequeue();

    /** Returns the front element without removing it; throws {@link java.util.NoSuchElementException} if empty. */
    T peek();

    boolean isEmpty();

    int size();
}
