package ds.heap;

import java.util.Arrays;

/**
 * A Binary Max-Heap implementation tailored for Priority Queue operations.
 * Stores Key-Value pairs where the Key is the priority (higher is better).
 * <p>
 * This is the counterpart to {@link MinHeap}, offering O(log n) access to the maximum element.
 * </p>
 * @param <T> The type of objects stored in the heap.
 */
public class MaxHeap<T> {

    /**
     * Internal Entry class to hold key-value pairs.
     */
    public static class Entry<T> {
        public int key;    // Priority Score (Higher = Higher Priority)
        public T value;    // The actual object (e.g., Task, User, Data)
        
        public Entry(int key, T value) { 
            this.key = key; 
            this.value = value; 
        }
    }

    private Entry<T>[] heap;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;

    @SuppressWarnings("unchecked")
    public MaxHeap() {
        // Generic array creation requires casting
        this.heap = (Entry<T>[]) new Entry[DEFAULT_CAPACITY];
        this.size = 0;
    }

    /**
     * Inserts a new entry with the given priority key and value.
     * <p>Time Complexity: O(log n)</p>
     * @param key The priority key (larger values have higher priority).
     * @param value The value associated with the key.
     */
    public void insert(int key, T value) {
        ensureCapacity();
        heap[size] = new Entry<>(key, value);
        heapifyUp(size);
        size++;
    }

    /**
     * Returns the entry with the maximum key without removing it.
     * <p>Time Complexity: O(1)</p>
     * @return The entry with the maximum key.
     * @throws IllegalStateException if the heap is empty.
     */
    public Entry<T> peekMax() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }
        return heap[0];
    }

    /**
     * Removes and returns the entry with the maximum key.
     * <p>Time Complexity: O(log n)</p>
     * @return The entry with the maximum key.
     * @throws IllegalStateException if the heap is empty.
     */
    public Entry<T> extractMax() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }
        
        Entry<T> max = heap[0];
        heap[0] = heap[size - 1];
        // Help Garbage Collector
        heap[size - 1] = null;
        size--;
        
        if (size > 0) {
            heapifyDown(0);
        }
        
        return max;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    // ----------------------------------------------------------------------
    // Helper Methods
    // ----------------------------------------------------------------------

    private void heapifyUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            // MaxHeap Property: Parent must be >= Child
            // If Parent < Child, we must swap
            if (heap[parent].key >= heap[i].key) {
                break;
            }
            
            swap(i, parent);
            i = parent;
        }
    }

    private void heapifyDown(int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int largest = i;

            // Find the largest among node, left child, and right child
            if (left < size && heap[left].key > heap[largest].key) {
                largest = left;
            }
            if (right < size && heap[right].key > heap[largest].key) {
                largest = right;
            }

            if (largest == i) {
                break;
            }

            swap(i, largest);
            i = largest;
        }
    }

    private void ensureCapacity() {
        if (size == heap.length) {
            heap = Arrays.copyOf(heap, size * 2);
        }
    }

    private void swap(int i, int j) {
        Entry<T> temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}