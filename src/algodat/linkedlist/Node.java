package algodat.linkedlist;

/**
 * Node of a singly linked list: a value plus a reference to the next node.
 *
 * @param <T> element type
 */
public class Node<T> {
    public T data;
    public Node<T> next;

    public Node(T data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return String.valueOf(data);
    }
}
