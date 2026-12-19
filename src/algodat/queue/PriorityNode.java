package algodat.queue;

/**
 * A value paired with an integer priority. A <b>lower</b> number means a <b>higher</b> priority.
 */
public class PriorityNode<T> implements Comparable<PriorityNode<T>> {
    private final T value;
    private final int priority;

    public PriorityNode(T value, int priority) {
        this.value = value;
        this.priority = priority;
    }

    public T getValue() {
        return value;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(PriorityNode<T> other) {
        return Integer.compare(priority, other.priority);
    }

    @Override
    public String toString() {
        return value + "(p=" + priority + ")";
    }
}
