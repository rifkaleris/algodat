package algodat.demo;

import algodat.queue.CircularArrayQueue;
import algodat.queue.DoublyLinkedQueue;
import algodat.queue.LinkedQueue;
import algodat.queue.PriorityQueue;
import algodat.queue.Queue;
import algodat.stack.LinkedStack;
import algodat.stack.Stack;
import java.util.NoSuchElementException;

/** Demonstrates every queue implementation plus a stack+queue palindrome checker. */
public final class QueueDemo {
    private QueueDemo() {
    }

    public static void main(String[] args) {
        System.out.println("=== QUEUE DEMO ===");
        fifo("LinkedQueue", new LinkedQueue<>());
        fifo("DoublyLinkedQueue", new DoublyLinkedQueue<>());
        circularArray();
        priority();
        palindromes();
    }

    private static void fifo(String name, Queue<String> queue) {
        System.out.println("\n-- " + name + " --");
        queue.enqueue("first");
        queue.enqueue("second");
        queue.enqueue("third");
        System.out.println("queue = " + queue + ", peek = " + queue.peek());
        System.out.println("dequeue -> " + queue.dequeue() + ", " + queue.dequeue() + ", " + queue.dequeue());
        try {
            queue.dequeue();
        } catch (NoSuchElementException e) {
            System.out.println("dequeue on empty -> NoSuchElementException");
        }
    }

    private static void circularArray() {
        System.out.println("\n-- CircularArrayQueue (capacity 3) --");
        CircularArrayQueue<Integer> queue = new CircularArrayQueue<>(3);
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        System.out.println("full: " + queue + ", isFull=" + queue.isFull());
        try {
            queue.enqueue(4);
        } catch (IllegalStateException e) {
            System.out.println("enqueue when full -> " + e.getMessage());
        }
        System.out.println("dequeue -> " + queue.dequeue() + ", dequeue -> " + queue.dequeue());
        queue.enqueue(4);
        queue.enqueue(5);
        System.out.println("after wrap-around: " + queue + " (size=" + queue.size() + ")");
    }

    private static void priority() {
        System.out.println("\n-- PriorityQueue (lower number = served first) --");
        PriorityQueue<String> pq = new PriorityQueue<>();
        pq.enqueue("write report", 3);
        pq.enqueue("fix server outage", 1);
        pq.enqueue("reply to email", 3);
        pq.enqueue("prepare demo", 2);
        System.out.println("queue = " + pq);
        StringBuilder order = new StringBuilder();
        while (!pq.isEmpty()) {
            order.append(pq.dequeue()).append(" | ");
        }
        System.out.println("service order: " + order);
    }

    private static void palindromes() {
        System.out.println("\n-- Palindrome checker (stack + queue) --");
        String[] inputs = {"Racecar", "A man, a plan, a canal: Panama", "hello", "", "No lemon, no melon"};
        for (String s : inputs) {
            System.out.printf("  \"%s\" -> %s%n", s, isPalindrome(s) ? "palindrome" : "not a palindrome");
        }
    }

    /** Ignores case and non-alphanumerics: the stack yields letters reversed, the queue in order. */
    public static boolean isPalindrome(String text) {
        Stack<Character> stack = new LinkedStack<>();
        Queue<Character> queue = new LinkedQueue<>();
        for (char c : text.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                char lower = Character.toLowerCase(c);
                stack.push(lower);
                queue.enqueue(lower);
            }
        }
        while (!stack.isEmpty()) {
            if (!stack.pop().equals(queue.dequeue())) {
                return false;
            }
        }
        return true;
    }
}
