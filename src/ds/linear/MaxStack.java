package ds.linear;

/**
 * A specialized Stack implementation that supports retrieving the maximum element in O(1).
 * Uses an auxiliary stack to track the maximum value at each level.
 */
public class MaxStack {

    // Inner class for integer-specific nodes (Primitive optimization)
    private static class IntNode {
        int data;
        IntNode next;
        
        public IntNode(int data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private IntNode stackTop;
    private IntNode maxStackTop; // Auxiliary stack for tracking maximums
    
    public MaxStack() {
        stackTop = null;
        maxStackTop = null;
    }
    
    /**
     * Pushes an element onto the stack.
     * Updates the auxiliary max-stack to maintain O(1) getMax access.
     * <p>Time Complexity: O(1)</p>
     * @param data The integer value to push.
     */
    public void push(int data) {
        // 1. Push to main stack
        IntNode newNode = new IntNode(data);
        newNode.next = stackTop;
        stackTop = newNode;
        
        // 2. Calculate new max and push to auxiliary stack
        int currentMax = data;
        if (maxStackTop != null) {
            if (maxStackTop.data > currentMax) {
                currentMax = maxStackTop.data;
            }
        }
        
        IntNode newMaxNode = new IntNode(currentMax);
        newMaxNode.next = maxStackTop;
        maxStackTop = newMaxNode;
    }

    /**
     * Removes and returns the element at the top of the stack.
     * <p>Time Complexity: O(1)</p>
     * @return The popped element.
     */
    public int pop() {
        if (stackTop == null || maxStackTop == null) {
            throw new RuntimeException("Stack is empty");
        }
        
        // Pop from main stack
        int poppedValue = stackTop.data;
        stackTop = stackTop.next;
        
        // Pop from max stack (to stay in sync)
        maxStackTop = maxStackTop.next;
        
        return poppedValue;
    }

    /**
     * Retrieves the maximum element in the stack without removing it.
     * <p>Time Complexity: O(1)</p>
     * @return The maximum integer currently in the stack.
     */
    public int getMax() {
        if (maxStackTop == null) {
            throw new RuntimeException("Stack is empty");
        }
        return maxStackTop.data;
    }
}