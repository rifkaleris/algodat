package algodat.demo;

import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;
import algodat.stack.Stack;
import java.util.EmptyStackException;

/** Demonstrates {@link LinkedStack} and {@link InfixToPostfix}. */
public final class StackDemo {
    private StackDemo() {
    }

    public static void main(String[] args) {
        System.out.println("=== STACK DEMO ===");
        Stack<Integer> stack = new LinkedStack<>();
        for (int i = 1; i <= 4; i++) {
            stack.push(i * 10);
        }
        System.out.println("pushed 10,20,30,40 -> " + stack + " (top first), size=" + stack.size());
        System.out.println("peek = " + stack.peek() + ", pop = " + stack.pop() + ", pop = " + stack.pop());
        System.out.println("now " + stack + ", isEmpty=" + stack.isEmpty());
        stack.pop();
        stack.pop();
        try {
            stack.pop();
        } catch (EmptyStackException e) {
            System.out.println("pop on empty stack -> EmptyStackException");
        }

        System.out.println("\nInfix -> postfix:");
        String[] expressions = {"A+B*C", "(A+B)*C", "A*(B+C)/D", "A^B^C", "A-B-C", "(2+3)*4-5"};
        for (String infix : expressions) {
            System.out.printf("  %-12s -> %s%n", infix, InfixToPostfix.convert(infix));
        }
        System.out.println("\nEvaluation of numeric expressions:");
        String[] numeric = {"(2+3)*4-5", "2^3^2", "9-3-2", "8/(4-2)"};
        for (String infix : numeric) {
            String postfix = InfixToPostfix.convert(infix);
            System.out.printf("  %-10s -> %-8s = %d%n", infix, postfix, InfixToPostfix.evaluate(postfix));
        }
        try {
            InfixToPostfix.convert("(A+B");
        } catch (IllegalArgumentException e) {
            System.out.println("\nunbalanced input -> " + e.getMessage());
        }
    }
}
