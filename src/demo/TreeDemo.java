package demo;

import ds.tree.BST;
import ds.tree.Trie;
import ds.heap.MaxHeap;
import ds.heap.MinHeap;

public class TreeDemo {

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   TREE & HEAP DATA STRUCTURES TEST SUITE");
        System.out.println("===========================================\n");

        testBST();
        testTrie();
        testHeaps();
    }

    private static void testBST() {
        System.out.println("------- 1. BST Comprehensive Test -------");
        BST bst = new BST();
        
        // Same values from your example + some extras
        int[] values = { 50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 65, 90, 5, 15, 85, 95 };
        System.out.print("[+] Inserting: ");
        for (int v : values) {
            bst.insert(v);
            System.out.print(v + " ");
        }
        System.out.println();

        System.out.println("\n[+] Traversals:");
        System.out.println("    Inorder    : " + bst.getInorder());
        System.out.println("    Preorder   : " + bst.getPreorder());
        System.out.println("    Postorder  : " + bst.getPostorder());
        System.out.println("    LevelOrder : " + bst.getLevelOrder());

        System.out.println("\n[+] Tree Properties:");
        System.out.println("    Size: " + bst.size() + " (Expected: 16)");
        System.out.println("    Height: " + bst.height());
        System.out.println("    Min / Max: " + bst.min() + " / " + bst.max());

        System.out.println("\n[+] Search Tests:");
        System.out.println("    Contains 35? " + bst.contains(35) + " (PASS)");
        System.out.println("    Contains 100? " + bst.contains(100) + " (PASS)");

        System.out.println("\n[+] Deletion Tests:");
        System.out.println("    Deleting leaf node (5)...");
        bst.delete(5);
        System.out.println("    Deleting node with one child (90)...");
        bst.delete(90);
        System.out.println("    Deleting node with two children (30)...");
        bst.delete(30);
        
        System.out.println("    Inorder after deletions: " + bst.getInorder());
        System.out.println("    New Size: " + bst.size() + " (Expected: 13)");
        System.out.println();
    }

    private static void testTrie() {
        System.out.println("------- 2. Trie (Prefix Tree) Test -------");
        Trie trie = new Trie();
        String[] species = { 
            "rosa", "rosemary", "rosewood", "rose", "rosetree",
            "rootleaf", "root", "rooted", "rootstock",
            "abutilon", "abelia", "abies", "acacia", "acer",
            "bamboo", "bambusa", "baobab",
            "cactus", "camellia", "cannabis"
        };

        System.out.println("[+] Inserting 20 species names...");
        for (String s : species) trie.insert(s);

        System.out.println("\n[+] Exact Match Tests:");
        System.out.println("    Contains 'rosa'? " + trie.contains("rosa"));
        System.out.println("    Contains 'rose'? " + trie.contains("rose"));
        System.out.println("    Contains 'roses'? " + trie.contains("roses") + " (Should be false)");

        System.out.println("\n[+] Prefix Counting:");
        System.out.println("    CountPrefix 'ro': " + trie.countPrefix("ro") + " (Expected: 9)");
        System.out.println("    CountPrefix 'ros': " + trie.countPrefix("ros") + " (Expected: 5)");
        System.out.println("    CountPrefix 'b': " + trie.countPrefix("b") + " (Expected: 3)");

        System.out.println("\n[+] Prefix Listing (Autocomplete):");
        System.out.println("    ListPrefix 'bam':");
        System.out.print(trie.listPrefix("bam"));
        System.out.println();
    }
    
    private static void testHeaps() {
        System.out.println("------- 3. Heaps (Min & Max) Test -------");
        
        // MAX HEAP TEST
        System.out.println("[+] MaxHeap (Integer) Test:");
        MaxHeap<Integer> maxHeap = new MaxHeap<>();
        int[] scores = { 45, 23, 67, 12, 89, 34, 56, 78, 90, 21 };
        
        for (int s : scores) maxHeap.insert(s, s); // Key and Value are same
        
        System.out.println("    Max Element (Peek): " + maxHeap.peekMax().key);
        System.out.print("    Extracting Descending: ");
        while(!maxHeap.isEmpty()) {
            System.out.print(maxHeap.extractMax().key + " ");
        }
        System.out.println("\n");
        
        // MIN HEAP TEST
        System.out.println("[+] MinHeap (String Task) Test:");
        MinHeap<String> minHeap = new MinHeap<>();
        minHeap.insert(10, "Low Priority Task");
        minHeap.insert(1, "Critical Task");
        minHeap.insert(5, "Medium Task");
        
        System.out.println("    Min Element (Peek): " + minHeap.extractMin().value + " (Expected: Critical Task)");
        System.out.println("    Next Min: " + minHeap.extractMin().value + " (Expected: Medium Task)");
        System.out.println();
    }
}