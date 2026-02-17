package ds.heap;

import java.util.Arrays;

/**
 * A Binary Min-Heap implementation tailored for Priority Queue operations.
 * Stores Key-Value pairs where the Key is the priority (lower is better).
 * * @param <T> The type of objects stored in the heap.
 */
public class MinHeap<T> {

    /**
     * Internal Entry class to hold key-value pairs.
     */
    public static class Entry<T> {
        public int key;    // Priority / Distance / Cost
        public T value;    // The actual object (e.g., Vertex)
        
        public Entry(int key, T value) { 
            this.key = key; 
            this.value = value; 
        }
    }

    private Entry<T>[] heap;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;

    @SuppressWarnings("unchecked")
    public MinHeap() {
        // Generic array creation requires casting
        this.heap = (Entry<T>[]) new Entry[DEFAULT_CAPACITY];
        this.size = 0;
    }

    /** * Inserts a new entry with the given key and value.
     * <p>Time Complexity: O(log n)</p>
     * @param key The priority key (smaller values have higher priority).
     * @param value The value associated with the key.
     */
    public void insert(int key, T value) {
        ensureCapacity();
        heap[size] = new Entry<>(key, value);
        heapifyUp(size);
        size++;
    }

    /** * Removes and returns the entry with the smallest key.
     * <p>Time Complexity: O(log n)</p>
     * @return The entry with the minimum key.
     * @throws IllegalStateException if the heap is empty.
     */
    public Entry<T> extractMin() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }
        
        Entry<T> min = heap[0];
        heap[0] = heap[size - 1];
        // Help GC
        heap[size - 1] = null;
        size--;
        
        if (size > 0) {
            heapifyDown(0);
        }
        return min;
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
            int p = (i - 1) / 2;
            if (heap[i].key >= heap[p].key) break;
            
            swap(i, p);
            i = p;
        }
    }

    private void heapifyDown(int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int smallest = i;

            if (left < size && heap[left].key < heap[smallest].key) smallest = left;
            if (right < size && heap[right].key < heap[smallest].key) smallest = right;

            if (smallest == i) break;

            swap(i, smallest);
            i = smallest;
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