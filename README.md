<div align="center">

# ⚡ Algodat

**A Zero-Dependency Java Algorithms & Data Structures Library**

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Modules](https://img.shields.io/badge/Modules-8-2563EB?style=for-the-badge)](src/algodat)
[![Dependencies](https://img.shields.io/badge/Dependencies-Zero-10B981?style=for-the-badge)]()
[![Tests](https://img.shields.io/badge/Self%20Tests-1167%20Passed-success?style=for-the-badge&logo=checkmarx&logoColor=white)](src/algodat/demo/SelfTest.java)

</div>

---

## 📖 About the Library
**Algodat** is a lightweight algorithms and data structures library written in **Java 17+** with **zero external dependencies**. It is designed for learning, algorithmic experimentation, and as a clean reference for pure Java data structure implementations.

---

## 🧭 Modules & Documentation

| Category | Module | Documentation |
| :--- | :--- | :--- |
| **Linear** | Linked List (Singly, Doubly, Circular) | [View Docs](./docs/LINKED_LIST.md) |
| **Linear** | Stack (LinkedStack, Infix to Postfix) | [View Docs](./docs/STACK.md) |
| **Linear** | Queue (Linked, Circular Array, Priority) | [View Docs](./docs/QUEUE.md) |
| **Non-Linear** | Tree (Binary Tree, BST, Heap Tree) | [View Docs](./docs/TREE.md) |
| **Non-Linear** | Graph (Dijkstra, MST, Cycle Detection) | [View Docs](./docs/GRAPH.md) |
| **Algorithms** | Sorting (Bubble, Insertion, Merge, Quick, Selection) | [View Docs](./docs/SORTING.md) |
| **Report** | Technical Report & Complexity Analysis | [Read Report](./docs/TECHNICAL_REPORT.md) |

---

## 📂 Directory Structure

```text
algodat/
├── docs/                 # Module documentation & technical report
└── src/
    └── algodat/
        ├── demo/         # Usage examples & SelfTest
        ├── graph/        # Graph, Dijkstra, MST, and CycleDetection
        ├── linkedlist/   # Singly, Doubly, and Circular Linked Lists
        ├── oop/          # OOP concept examples (Shape, Circle, etc.)
        ├── queue/        # Queue, CircularArray, DoublyLinked, PriorityQueue
        ├── sorting/      # Collection of sorting algorithms
        ├── stack/        # Stack & Infix-to-Postfix converter
        └── tree/         # BinaryTree, BST, and HeapTree
