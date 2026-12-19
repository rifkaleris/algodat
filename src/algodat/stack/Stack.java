package algodat.stack;

/**
 * Stack ADT (LIFO).
 *
 * @param <T> element type
 */
public interface Stack<T> {
    void push(T value);

    /** Removes and returns the top element; throws {@link java.util.EmptyStackException} if empty. */
    T pop();

    /** Returns the top element without removing it; throws {@link java.util.EmptyStackException} if empty. */
    T peek();

    boolean isEmpty();

    int size();
}
