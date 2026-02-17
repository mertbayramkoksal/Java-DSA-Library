# Java Data Structures & Algorithms (DSA) Library

![Java](https://img.shields.io/badge/Language-Java-orange.svg) ![Status](https://img.shields.io/badge/Status-Completed-brightgreen.svg) ![License](https://img.shields.io/badge/License-MIT-blue.svg)

A comprehensive, efficient, and low-level implementation of fundamental data structures and algorithms in Java.

This library is constructed **from scratch** (without relying on Java's built-in Collection Framework for core logic) to demonstrate a deep understanding of memory management, time complexity optimization, and object-oriented design patterns including **Generics**.

---

## Key Features

* **Type Safety:** Fully generic implementations (`<T>`) allowing structures to store any data type while maintaining type safety.
* **Optimization:**
    * **LinkedList:** Tail-pointer optimization for $O(1)$ insertions.
    * **MaxStack:** Constant time $O(1)$ retrieval of the maximum element using auxiliary storage.
    * **Union-Find:** Implemented with **Path Compression** and **Union by Rank** for near-constant time operations.
    * **Heaps:** Dynamic resizing arrays (ArrayList-like behavior) to handle variable loads.
* **Clean Architecture:** Modular package structure separating Linear, Tree, Heap, and Graph implementations.
* **Zero Dependencies:** Built using only standard Java libraries.

---

## Modules

### 1. Linear Structures (`ds.linear`)
Fundamental sequential data structures.
* **`LinkedList`:** Singly linked list with efficient tail operations and prefix duplicate detection logic.
* **`MaxStack`:** A specialized stack that tracks the maximum value in real-time ($O(1)$).
* **`Queue`:** Generic FIFO queue implementation.
* **`Bag`:** Lightweight collection for history tracking and unordered storage.

### 2. Trees & Tries (`ds.tree`)
Hierarchical data structures.
* **`BST` (Binary Search Tree):** Recursive implementation supporting Inorder, Preorder, Postorder, and Level-Order (BFS) traversals. Includes node removal handling for leaf, single-child, and two-child cases.
* **`Trie` (Prefix Tree):** Optimized for dictionary operations, strictly typed for lowercase English alphabets to minimize memory footprint. Supports prefix counting and autocomplete listing.

### 3. Heaps (`ds.heap`)
Priority queue implementations.
* **`MinHeap<T>`:** Generic binary heap used as the backbone for Dijkstra's and Kruskal's algorithms.
* **`MaxHeap<T>`:** Counterpart implementation for max-priority scheduling.
* **Feature:** Both heaps support automatic array resizing when capacity is reached.

### 4. Graph Algorithms (`ds.graph`)
Advanced graph processing tools.
* **`Graph`:** Adjacency List representation supporting both directed and undirected weighted edges.
* **`Dijkstra`:** Shortest path algorithm implementation using a custom Priority Queue.
* **`Kruskal`:** Minimum Spanning Tree (MST) algorithm utilizing a custom Disjoint-Set (Union-Find) data structure.

---

## Usage & Demos

The project includes a `demo` package with driver code to visualize how the library works.

---

## Complexity Analysis

A detailed theoretical analysis of **Time and Space Complexity** for all implemented data structures and algorithms — including **Big-O notation for worst-case and average-case scenarios** — is available in the documentation.

👉 **[Read the Complexity Analysis Report](docs/ComplexityAnalysis.md)**

This report includes:

- Formal time complexity breakdowns
- Space complexity analysis
- Amortized analysis (Union-Find)
- Graph algorithm complexity comparisons
- Edge-case behavior explanations

---

## Developer

**Mert Bayram Köksal**  
Computer Engineering Student at **Koç University**

This project was developed to master the internal mechanics of data structures beyond standard library abstractions.

---

