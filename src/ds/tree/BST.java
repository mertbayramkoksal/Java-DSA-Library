package ds.tree;

/**
 * A standard Binary Search Tree (BST) implementation.
 * Supports standard operations like insert, delete, search, and traversals.
 * <p>
 * Does not support self-balancing. Worst-case height is O(N).
 * </p>
 */
public class BST {

    /**
     * Internal node class for BST.
     */
    private static class Node {
        int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
        }
    }

    private Node root;

    /** Creates an empty BST. */
    public BST() {
        root = null;
    }

    /**
     * Inserts the given key into the BST.
     * Duplicate keys are ignored to maintain unique elements.
     * <p>Time Complexity: O(H), where H is the height of the tree.</p>
     * @param key The integer key to insert.
     */
    public void insert(int key) {
        root = insertRec(root, key);
    }

    /**
     * Checks if the key exists in the BST.
     * <p>Time Complexity: O(H)</p>
     * @param key The key to search for.
     * @return {@code true} if found, {@code false} otherwise.
     */
    public boolean contains(int key) {
        return containsRec(root, key);
    }

    /**
     * Deletes the given key from the BST if it exists.
     * <p>Time Complexity: O(H)</p>
     * @param key The key to delete.
     */
    public void delete(int key) {
        root = deleteRec(root, key);
    }

    public int size() {
        return sizeRec(root);
    }

    /**
     * Returns the height of the tree.
     * Returns -1 for an empty tree.
     */
    public int height() {
        return heightRec(root);
    }

    /**
     * Returns the minimum key in the BST.
     * @throws IllegalStateException if the tree is empty.
     */
    public int min() {
        if (root == null) throw new IllegalStateException("Tree is empty");
        Node minNode = findMin(root);
        return minNode.key;
    }

    /**
     * Returns the maximum key in the BST.
     * @throws IllegalStateException if the tree is empty.
     */
    public int max() {
        if (root == null) throw new IllegalStateException("Tree is empty");
        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.key;
    }

    // ----------------------------------------------------------------------
    // Traversals
    // ----------------------------------------------------------------------

    public String getInorder() {
        StringBuilder sb = new StringBuilder();
        inorderRec(root, sb);
        return sb.toString().trim();
    }

    public String getPreorder() {
        StringBuilder sb = new StringBuilder();
        preorderRec(root, sb);
        return sb.toString().trim();
    }

    public String getPostorder() {
        StringBuilder sb = new StringBuilder();
        postorderRec(root, sb);
        return sb.toString().trim();
    }

    /**
     * Performs a level-order traversal (Breadth-First Search).
     * @return String representation of the traversal.
     */
    public String getLevelOrder() {
        if (root == null) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        // Using a standard queue logic here. 
        // You can use java.util.LinkedList as Queue or your own ds.linear.Queue
        java.util.Queue<Node> queue = new java.util.LinkedList<>();
        queue.add(root);
        
        while (!queue.isEmpty()) {
            Node current = queue.poll();
            sb.append(current.key).append(" ");
            
            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        
        return sb.toString().trim();
    }

    // ----------------------------------------------------------------------
    // Private Helpers
    // ----------------------------------------------------------------------

    private Node insertRec(Node node, int key) {
        if (node == null) {
            return new Node(key);
        }
        
        if (key < node.key) {
            node.left = insertRec(node.left, key);
        } else if (key > node.key) {
            node.right = insertRec(node.right, key);
        }
        // Duplicate keys are ignored (do nothing)
        return node;
    }

    private boolean containsRec(Node node, int key) {
        if (node == null) {
            return false;
        }
        if (key == node.key) {
            return true;
        }
        return (key < node.key) ? containsRec(node.left, key) : containsRec(node.right, key);
    }

    private Node deleteRec(Node node, int key) {
        if (node == null) {
            return null;
        }
        
        if (key < node.key) {
            node.left = deleteRec(node.left, key);
        } else if (key > node.key) {
            node.right = deleteRec(node.right, key);
        } else {
            // Node to be deleted found
            
            // Case 1: No child or one child
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            
            // Case 2: Two children
            // Find inorder successor (smallest in the right subtree)
            Node smallestBigger = findMin(node.right);
            node.key = smallestBigger.key;
            // Delete the successor
            node.right = deleteRec(node.right, smallestBigger.key);
        }
        return node;
    }

    private Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    private int sizeRec(Node node) {
        if (node == null) return 0;
        return 1 + sizeRec(node.left) + sizeRec(node.right);
    }

    private int heightRec(Node node) {
        if (node == null) return -1;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    private void inorderRec(Node node, StringBuilder sb) {
        if (node == null) return;
        inorderRec(node.left, sb);
        sb.append(node.key).append(" ");
        inorderRec(node.right, sb);
    }

    private void preorderRec(Node node, StringBuilder sb) {
        if (node == null) return;
        sb.append(node.key).append(" ");
        preorderRec(node.left, sb);
        preorderRec(node.right, sb);
    }

    private void postorderRec(Node node, StringBuilder sb) {
        if (node == null) return;
        postorderRec(node.left, sb);
        postorderRec(node.right, sb);
        sb.append(node.key).append(" ");
    }
}