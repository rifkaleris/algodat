<div align="center">

# ⚡ Algodat

**A Zero-Dependency Java Algorithms & Data Structures Library**

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Modules](https://img.shields.io/badge/Modules-8-2563EB?style=for-the-badge)](src/algodat)
[![Dependencies](https://img.shields.io/badge/Dependencies-Zero-10B981?style=for-the-badge)]()
[![Tests](https://img.shields.io/badge/Self%20Tests-1167%20Passed-success?style=for-the-badge&logo=checkmarx&logoColor=white)](src/algodat/demo/SelfTest.java)

</div>

---

## 📖 Tentang Library
**Algodat** adalah pustaka (library) algoritma dan struktur data berbahasa **Java 17+** yang ringan dan dibuat tanpa *external dependencies*. Cocok digunakan untuk kebutuhan pembelajaran, eksperimen algoritma, maupun referensi implementasi struktur data murni.

---

## 🧭 Peta Modul & Dokumentasi

| Kategori | Modul | File Dokumentasi |
| :--- | :--- | :--- |
| **Linear** | Linked List (Singly, Doubly, Circular) | [Lihat Docs](./docs/LINKED_LIST.md) |
| **Linear** | Stack (LinkedStack, Infix to Postfix) | [Lihat Docs](./docs/STACK.md) |
| **Linear** | Queue (Linked, Circular Array, Priority) | [Lihat Docs](./docs/QUEUE.md) |
| **Non-Linear** | Tree (Binary Tree, BST, Heap Tree) | [Lihat Docs](./docs/TREE.md) |
| **Non-Linear** | Graph (Dijkstra, MST, Cycle Detection) | [Lihat Docs](./docs/GRAPH.md) |
| **Algorithms** | Sorting (Bubble, Insertion, Merge, Quick, Selection) | [Lihat Docs](./docs/SORTING.md) |
| **Report** | Laporan Teknis & Analisis Kompleksitas | [Baca Laporan](./docs/TECHNICAL_REPORT.md) |

---

## 📂 Struktur Direktori

```text
algodat/
├── docs/                 # Dokumentasi per modul & laporan teknis
└── src/
    └── algodat/
        ├── demo/         # Contoh penggunaan & SelfTest
        ├── graph/        # Implementasi Graph, Dijkstra, MST, CycleDetection
        ├── linkedlist/   # Singly, Doubly, dan Circular Linked List
        ├── oop/          # Contoh konsep OOP (Shape, Circle, dll.)
        ├── queue/        # Queue, CircularArray, DoublyLinked, PriorityQueue
        ├── sorting/      # Kumpulan algoritma pengurutan
        ├── stack/        # Stack & konversi Infix ke Postfix
        └── tree/         # BinaryTree, BST, dan HeapTree
