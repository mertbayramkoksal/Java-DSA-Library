package ds.linear;

/**
 * A specialized Bag collection implemented using a Singly Linked List.
 * Allows duplicates and supports efficient addition.
 * Used primarily for history tracking and duplicate detection.
 */
public class Bag {
    private ListNode head;

    /**
     * Adds a new element to the bag.
     * <p>Time Complexity: O(1)</p>
     * @param data The string to add to the bag.
     */
    public void add(String data) {
        ListNode newNode = new ListNode(data);
        newNode.setNext(head);
        head = newNode;
    }

    /**
     * Checks if the bag contains the specified element.
     * <p>Time Complexity: O(N)</p>
     * @param data The element to search for.
     * @return {@code true} if the element exists, {@code false} otherwise.
     */
    public boolean contains(String data) {
        ListNode currentNode = head;
        
        while (currentNode != null) {
            if (currentNode.getData() != null && currentNode.getData().equals(data)) {
                return true;
            }
            currentNode = currentNode.getNext();
        }
        return false;
    }
}