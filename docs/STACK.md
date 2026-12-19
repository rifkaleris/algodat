| [Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | **[ Stack ]** | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md) |
|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|

---

# Stack — `algodat.stack`

A `Stack<T>` interface, a linked implementation built by **composition** over `SinglyLinkedList`, and an infix-to-postfix converter that uses it.

## Overview

| Type | Kind | Description |
|---|---|---|
| `Stack<T>` | interface (ADT) | LIFO contract: `push`, `pop`, `peek`, `isEmpty`, `size` |
| `LinkedStack<T>` | class | Implements `Stack<T>` by composing a `SinglyLinkedList<T>`; top of stack = list head |
| `InfixToPostfix` | utility | Shunting-yard conversion plus postfix evaluation, built on `LinkedStack` |

## API Reference

| Type | Member | Description |
|---|---|---|
| `Stack<T>` | `void push(T)` | Add to the top |
| `Stack<T>` | `T pop()` | Remove and return the top; `EmptyStackException` if empty |
| `Stack<T>` | `T peek()` | Return the top without removing; `EmptyStackException` if empty |
| `Stack<T>` | `boolean isEmpty()`, `int size()` | State queries |
| `LinkedStack<T>` | `clear()`, `toString()` | Empty the stack; `[top, ..., bottom]` format |
| `InfixToPostfix` | `static String convert(String infix)` | Infix to postfix, e.g. `A+B*C` to `ABC*+` |
| `InfixToPostfix` | `static int evaluate(String postfix)` | Evaluate a postfix expression of single-digit operands |

Supported expression syntax for `InfixToPostfix`: single-letter or single-digit operands, operators `+ - * / % ^` and parentheses. `^` is right-associative (`A^B^C` becomes `ABC^^`); all other operators are left-associative. Whitespace is ignored. Malformed input throws `IllegalArgumentException`.

## Time & Space Complexity

| Operation | Time | Space |
|---|---|---|
| `push`, `pop`, `peek`, `isEmpty`, `size` | O(1) | O(1) |
| `clear` | O(1) | O(1) |
| `InfixToPostfix.convert` (n characters) | O(n) | O(n) |
| `InfixToPostfix.evaluate` (n characters) | O(n) | O(n) |
| Stack holding n items | n/a | O(n) |

## Java Usage Example

```java
import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;
import algodat.stack.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<Integer> stack = new LinkedStack<>();
        stack.push(10);
        stack.push(20);
        System.out.println(stack.peek());         // 20
        System.out.println(stack.pop());          // 20
        System.out.println(stack.size());         // 1

        String postfix = InfixToPostfix.convert("(A+B)*C");
        System.out.println(postfix);              // AB+C*
        System.out.println(InfixToPostfix.evaluate(InfixToPostfix.convert("(2+3)*4-5")));   // 15
    }
}
```

## Run the Demo

```bash
# compile once (see README Quick Start), then:
java -cp out algodat.demo.StackDemo
# or from the packaged jar:
java -cp out/algodat.jar algodat.demo.StackDemo
```

---

[← Prev: Sorting](SORTING.md) | [Home](../README.md) | [Next: Queue →](QUEUE.md)
