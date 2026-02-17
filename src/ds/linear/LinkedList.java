package ds.linear;

/**
 * A custom Singly Linked List implementation.
 * Supports O(1) insertion at the tail and efficient prefix duplicate detection.
 */
public class LinkedList {
    
    private ListNode head;
    private ListNode tail; // Optimization: Keep track of tail for O(1) add
    private int size;

    public LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Adds a new node with the specified data at the end of the list.
     * Time Complexity: O(1) - Optimized with tail pointer.
     * @param data The string data to add.
     */
    public void add(String data) {
        ListNode newNode = new ListNode(data);
        
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    /**
     * Returns the data of the node at the specified index.
     * Time Complexity: O(n)
     * @param index The index of the element to return.
     * @return The data at the index, or null if index is out of bounds.
     */
    public String get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }

        ListNode currentNode = head;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.getNext();
        }
        return currentNode.getData();
    }

    /**
     * Returns the number of elements in the list.
     */
    public int size() {
        return size;
    }

    /**
     * Detects if any string in the list shares the same prefix of a given length.
     * Uses a Bag data structure to track seen prefixes.
     * * @param prefixLength The length of the prefix to check (e.g., 4).
     * @return The first duplicate prefix found, or null if no duplicates exist.
     */
    public String findDuplicatePrefix(int prefixLength) {
        Bag seenPrefixes = new Bag();
        ListNode currentNode = head;

        while (currentNode != null) {
            String data = currentNode.getData();
            
            // Safety check: ensure string is long enough
            if (data != null && data.length() >= prefixLength) {
                String prefix = data.substring(0, prefixLength);
                
                if (seenPrefixes.contains(prefix)) {
                    return prefix; // Duplicate found
                }
                seenPrefixes.add(prefix);
            }
            
            currentNode = currentNode.getNext();
        }

        return null; // No duplicates found
    }
}