package demo;

import ds.linear.LinkedList;
import ds.linear.MaxStack;
import ds.linear.Queue;

public class LinearDemo {

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   LINEAR DATA STRUCTURES TEST SUITE");
        System.out.println("===========================================\n");

        testLinkedList();
        testMaxStack();
        testQueue();
    }

    private static void testLinkedList() {
        System.out.println("------- 1. LinkedList Comprehensive Test -------");
        LinkedList list = new LinkedList();
        
        System.out.println("[+] Inserting elements: One, Two, Three, Four, Five...");
        list.add("One");
        list.add("Two");
        list.add("Three");
        list.add("Four");
        list.add("Five");

        // Verify Size and Content
        System.out.println("    Size: " + list.size() + " (Expected: 5)");
        System.out.println("    Element at index 2: " + list.get(2) + " (Expected: Three)");
        System.out.println("    Element at index 0: " + list.get(0) + " (Expected: One)");
        System.out.println("    Element at index 4: " + list.get(4) + " (Expected: Five)");
        System.out.println("    Element at index 10 (OutOfBounds): " + list.get(10) + " (Expected: null)");

        // Duplicate Detection Test
        System.out.println("\n[+] Duplicate Detection Test:");
        LinkedList listDup = new LinkedList();
        listDup.add("ABCD_Start");
        listDup.add("WXYZ_Middle");
        listDup.add("PQRS_Unique");
        listDup.add("ABCD_End"); // Duplicate prefix 'ABCD'
        
        System.out.println("    List Contents: [ABCD_Start, WXYZ_Middle, PQRS_Unique, ABCD_End]");
        String duplicate = listDup.findDuplicatePrefix(4);
        System.out.println("    Searching for 4-char prefix duplicate...");
        
        if ("ABCD".equals(duplicate)) {
            System.out.println("    PASS: Detected duplicate prefix 'ABCD'.");
        } else {
            System.out.println("    FAIL: Expected 'ABCD', got " + duplicate);
        }
        System.out.println();
    }

    private static void testMaxStack() {
        System.out.println("------- 2. MaxStack (O(1) GetMax) Test -------");
        MaxStack stack = new MaxStack();

        int[] values = {3, 1, 5, 2, 10, 4};
        System.out.print("[+] Pushing values: ");
        for (int v : values) {
            stack.push(v);
            System.out.print(v + " ");
        }
        System.out.println();

        System.out.println("    Current Max: " + stack.getMax() + " (Expected: 10)");
        
        System.out.println("    Pop: " + stack.pop() + " (Popped 4)");
        System.out.println("    Current Max: " + stack.getMax() + " (Expected: 10)");
        
        System.out.println("    Pop: " + stack.pop() + " (Popped 10 - The Max!)");
        System.out.println("    Current Max: " + stack.getMax() + " (Expected: 5)");
        
        System.out.println("    Pop: " + stack.pop() + " (Popped 2)");
        System.out.println("    Current Max: " + stack.getMax() + " (Expected: 5)");

        System.out.println("    Pushing 20...");
        stack.push(20);
        System.out.println("    Current Max: " + stack.getMax() + " (Expected: 20)");
        System.out.println();
    }

    private static void testQueue() {
        System.out.println("------- 3. Queue Generic Test -------");
        Queue queue = new Queue();

        System.out.println("[+] Enqueueing tasks: Task_A, Task_B, Task_C");
        queue.enqueue("Task_A");
        queue.enqueue("Task_B");
        queue.enqueue("Task_C");

        System.out.println("    Queue Size: " + queue.size() + " (Expected: 3)");
        System.out.println("    Peek First: " + queue.peek() + " (Expected: Task_A)");

        System.out.println("[+] Dequeueing all items:");
        while (!queue.isEmpty()) {
            System.out.println("    Processing: " + queue.dequeue());
        }
        
        System.out.println("    Queue Empty? " + queue.isEmpty() + " (Expected: true)");
        
        // Exception Test
        try {
            System.out.println("    Trying to dequeue from empty queue...");
            queue.dequeue();
        } catch (RuntimeException e) {
            System.out.println("    PASS: Caught expected exception: " + e.getMessage());
        }
        System.out.println();
    }
}