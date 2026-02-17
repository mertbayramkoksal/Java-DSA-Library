package ds.tree;

/**
 * A Trie (Prefix Tree) implementation for storing strings.
 * Optimized for lowercase English alphabets (a-z).
 * Useful for autocomplete, spell checking, and prefix-based searches.
 */
public class Trie {

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord;
    }

    private final TrieNode root;

    public Trie() {
        this.root = new TrieNode();
    }

    /**
     * Inserts a word into the trie.
     * <p>Time Complexity: O(m), where m is the word length.</p>
     * @param word The string to insert (must be lowercase a-z).
     */
    public void insert(String word) {
        TrieNode current = root;
        
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            int index = c - 'a';
            
            // Validation for lowercase check could be added here
            if (index < 0 || index >= 26) {
                continue; // Skip invalid characters or throw exception
            }
            
            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }
            current = current.children[index]; // BUG FIX: Moved inside loop
        }
        current.isWord = true;
    }

    /**
     * Checks if the word exists in the trie.
     * <p>Time Complexity: O(m)</p>
     * @param word The word to search for.
     * @return {@code true} if the word exists, {@code false} otherwise.
     */
    public boolean contains(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isWord;
    }

    /**
     * Checks if there is any word in the trie that starts with the given prefix.
     * <p>Time Complexity: O(p), where p is the prefix length.</p>
     * @param prefix The prefix to search for.
     * @return {@code true} if any word starts with this prefix.
     */
    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    /**
     * Counts how many words start with the given prefix.
     * @param prefix The prefix to count.
     * @return The number of words matching the prefix.
     */
    public int countPrefix(String prefix) {
        TrieNode node = findNode(prefix);
        if (node == null) {
            return 0;
        }
        return countWords(node);
    }

    /**
     * Returns all words starting with the given prefix.
     * @param prefix The prefix to search for.
     * @return A list of words separated by newlines, or empty string.
     */
    public String listPrefix(String prefix) {
        TrieNode node = findNode(prefix);
        if (node == null) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        collectWords(node, prefix, sb);
        return sb.toString();
    }

    // ----------------------------------------------------------------------
    // Helper Methods
    // ----------------------------------------------------------------------

    private TrieNode findNode(String prefix) {
        TrieNode current = root;
        for (int i = 0; i < prefix.length(); i++) {
            char c = prefix.charAt(i);
            int index = c - 'a';
            if (index < 0 || index >= 26 || current.children[index] == null) {
                return null;
            }
            current = current.children[index];
        }
        return current;
    }

    private int countWords(TrieNode node) {
        if (node == null) return 0;
        
        int count = 0;
        if (node.isWord) {
            count++;
        }
        
        for (TrieNode child : node.children) {
            if (child != null) {
                count += countWords(child);
            }
        }
        return count;
    }

    private void collectWords(TrieNode node, String currentWord, StringBuilder result) {
        if (node.isWord) {
            result.append(currentWord).append("\n");
        }
        
        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                char c = (char) ('a' + i);
                collectWords(node.children[i], currentWord + c, result);
            }
        }
    }
}