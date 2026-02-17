# 📊 Complexity Analysis Report

This document provides a detailed theoretical analysis of the Time and Space complexity for the data structures and algorithms implemented in the **Java DSA Library**.

The analysis uses **Big-O Notation** to describe the worst-case and average-case performance scenarios.

---

## 1. Linear Data Structures (`ds.linear`)

### 🔗 LinkedList
A singly linked list implementation optimized with a tail pointer.

| Operation | Time Complexity | Space Complexity | Description |
| :--- | :--- | :--- | :--- |
| **Insert (Tail)** | `O(1)` | `O(1)` | Optimized using a `tail` reference. No traversal needed. |
| **Get (Index)** | `O(N)` | `O(1)` | Requires sequential traversal from the head to index `i`. |
| **Search (Value)**| `O(N)` | `O(1)` | Linear scan required to find an element. |
| **Delete** | `O(N)` | `O(1)` | Requires finding the predecessor node. |
| **Duplicate Check**| `O(N^2)`* | `O(N)` | *Current implementation uses a List-based Bag. Using a HashSet would optimize this to `O(N)`.* |

### ⚡ MaxStack
A stack that supports retrieving the maximum element in constant time.

| Operation | Time Complexity | Space Complexity | Description |
| :--- | :--- | :--- | :--- |
| **Push** | `O(1)` | `O(1)` | Pushes to the main stack and updates the auxiliary max-stack. |
| **Pop** | `O(1)` | `O(1)` | Removes from both stacks to keep states synchronized. |
| **GetMax** | `O(1)` | `O(1)` | Peeks the top of the auxiliary max-stack. |
| **Peek** | `O(1)` | `O(1)` | Standard stack peek operation. |

### 🚶 Queue
Generic FIFO (First-In-First-Out) queue.

| Operation | Time Complexity | Space Complexity | Description |
| :--- | :--- | :--- | :--- |
| **Enqueue** | `O(1)` | `O(1)` | Inserts at the tail using `rear` pointer. |
| **Dequeue** | `O(1)` | `O(1)` | Removes from the head using `front` pointer. |
| **Peek** | `O(1)` | `O(1)` | Accesses `front` data directly. |

---

## 2. Hierarchical Data Structures (`ds.tree`)

### 🌳 Binary Search Tree (BST)
A recursive BST implementation without self-balancing properties.

* **N**: Number of nodes
* **H**: Height of the tree

| Operation | Average Case | Worst Case | Space Complexity | Notes |
| :--- | :--- | :--- | :--- | :--- |
| **Insert** | `O(log N)` | `O(N)` | `O(H)` | Worst case occurs with sorted input (skewed tree). |
| **Search** | `O(log N)` | `O(N)` | `O(H)` | Depends on tree height. |
| **Delete** | `O(log N)` | `O(N)` | `O(H)` | Handles 3 cases (leaf, one child, two children). |
| **Traversals** | `O(N)` | `O(N)` | `O(H)` | Inorder, Preorder, Postorder visit every node. |

### 📚 Trie (Prefix Tree)
Specialized tree for string storage and retrieval.

* **L**: Length of the word
* **Σ**: Alphabet size (26 for English lowercase)

| Operation | Time Complexity | Space Complexity | Description |
| :--- | :--- | :--- | :--- |
| **Insert** | `O(L)` | `O(L * Σ)` | Creates nodes for each character. Space depends on alphabet size `Σ`. |
| **Search** | `O(L)` | `O(1)` | Traverses down the tree. Independent of total words stored. |
| **Prefix Count**| `O(L + S)` | `O(1)` | `S` is the size of the subtree (number of descendants). |
| **Autocomplete**| `O(L + K)` | `O(K)` | `K` is the total length of all words sharing the prefix. |

---

## 3. Heaps & Priority Queues (`ds.heap`)

### 🏔️ MinHeap & MaxHeap
Binary Heap implemented using dynamic arrays.

| Operation | Time Complexity | Space Complexity | Description |
| :--- | :--- | :--- | :--- |
| **Insert** | `O(log N)` | `O(1)` | Add to end, then `heapifyUp` (bubble up). |
| **Extract Min/Max**| `O(log N)` | `O(1)` | Swap root with end, remove, then `heapifyDown`. |
| **Peek** | `O(1)` | `O(1)` | Access the root element (index 0). |
| **Build Heap** | `O(N)` | `O(1)` | Using efficient bottom-up construction (if implemented). |

---

## 4. Graph Algorithms (`ds.graph`)

* **V**: Number of Vertices
* **E**: Number of Edges

### 🕸️ Graph Representation
Adjacency List implementation.

| Operation | Time Complexity | Space Complexity |
| :--- | :--- | :--- |
| **Add Edge** | `O(1)` | `O(V + E)` |
| **Get Adjacent** | `O(1)` | `O(1)` (Access time) |

### 📍 Dijkstra's Shortest Path
Calculates shortest paths from a source to all other nodes using a **Min-Priority Queue**.

* **Time Complexity:** `O(E log V)`
    * We extract the minimum element `V` times.
    * In the worst case, we decrease keys/insert neighbors `E` times.
    * Heap operations take `log V`.
* **Space Complexity:** `O(V + E)`
    * To store the graph and the distance/visited arrays.

### 🌉 Kruskal's Minimum Spanning Tree (MST)
Finds the MST using **Union-Find** data structure.

* **Time Complexity:** `O(E log E)` or `O(E log V)`
    * Sorting all edges takes `O(E log E)`.
    * Union-Find operations take nearly `O(1)` time (`α(V)`).
    * Since `E <= V^2`, `log E` is proportional to `log V`.
* **Space Complexity:** `O(V + E)`
    * To store the edge list and Union-Find arrays (`parent`, `rank`).

### 🔗 Union-Find (Disjoint Set)
Optimized with **Path Compression** and **Union by Rank**.

| Operation | Time Complexity | Description |
| :--- | :--- | :--- |
| **Find** | `≈ O(1)` | Uses Path Compression to flatten the tree structure. |
| **Union** | `≈ O(1)` | Uses Union by Rank to attach smaller trees to larger ones. |
| **Amortized** | `O(α(N))` | `α` is the Inverse Ackermann function, which is `<= 4` for all practical input sizes. |

---

## 📝 Summary Table

| Algorithm/Structure | Best Use Case | Primary Constraint |
| :--- | :--- | :--- |
| **LinkedList** | Constant time insertions at ends | Slow search `O(N)` |
| **BST** | Sorted data storage & search | Degrades to `O(N)` if unbalanced |
| **Trie** | Dictionary/Autocomplete | High memory usage per node |
| **Heap** | Priority Tasks / Scheduling | Not for searching arbitrary elements |
| **Dijkstra** | Shortest Path (Non-negative weights) | Slower on dense graphs |
| **Kruskal** | MST on Sparse Graphs | Requires sorting edges |