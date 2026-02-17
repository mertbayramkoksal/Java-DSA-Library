package ds.linear;

/**
 * A standard FIFO (First-In-First-Out) Queue implementation.
 * Uses a Singly Linked List with head (front) and tail (rear) pointers.
 */
public class Queue {
    private ListNode front;
    private ListNode rear;
    private int size;

    public Queue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    /**
     * Adds an element to the rear of the queue.
     * <p>Time Complexity: O(1)</p>
     * @param data The element to enqueue.
     */
    public void enqueue(String data) {
        ListNode newNode = new ListNode(data);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.setNext(newNode);
            rear = newNode;
        }
        size++;
    }

    /**
     * Removes and returns the element from the front of the queue.
     * <p>Time Complexity: O(1)</p>
     * @return The data from the front node.
     * @throws RuntimeException if the queue is empty.
     */
    public String dequeue() {
        if (front == null) {
            throw new RuntimeException("Queue is empty");
        }
        String data = front.getData();
        front = front.getNext();
        
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    /**
     * Retrieves, but does not remove, the head of this queue.
     * <p>Time Complexity: O(1)</p>
     */
    public String peek() {
        if (front == null) {
            throw new RuntimeException("Queue is empty");
        }
        return front.getData();
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }
}