package algodat.linkedlist;

/**
 * Node of a doubly linked list: adds a {@code prev} reference to {@link Node}.
 *
 * @param <T> element type
 */
public class DoubleNode<T> extends Node<T> {
    public DoubleNode<T> prev;

    public DoubleNode(T data) {
        super(data);
    }
}
