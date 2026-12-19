package algodat.queue;

import algodat.linkedlist.SinglyLinkedList;
import java.util.NoSuchElementException;

/**
 * Priority queue kept as a sorted {@link SinglyLinkedList} of {@link PriorityNode}s.
 * Enqueue is O(n) (ordered insertion, FIFO among equal priorities); dequeue and peek are O(1).
 * A lower priority number is served first.
 */
public class PriorityQueue<T> {
    private final SinglyLinkedList<PriorityNode<T>> list = new SinglyLinkedList<>();

    public void enqueue(T value, int priority) {
        int index = 0;
        for (PriorityNode<T> node : list) {
            if (node.getPriority() > priority) {
                break;
            }
            index++;
        }
        list.insert(index, new PriorityNode<>(value, priority));
    }

    public T dequeue() {
        if (list.isEmpty()) {
            throw new NoSuchElementException("Priority queue is empty");
        }
        return list.removeFirst().getValue();
    }

    public T peek() {
        if (list.isEmpty()) {
            throw new NoSuchElementException("Priority queue is empty");
        }
        return list.get(0).getValue();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.getLength();
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
