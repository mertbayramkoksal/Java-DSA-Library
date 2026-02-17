package ds.graph;

/**
 * Disjoint-Set (Union-Find) data structure implementation.
 * Supports efficient union and find operations using Path Compression and Union by Rank.
 * <p>Time Complexity: Almost O(1) (Inverse Ackermann function)</p>
 */
public class UnionFind {

    private int[] parent;
    private int[] rank; // Optimization: Height of the tree

    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        
        for (int i = 0; i < n; i++) {
            parent[i] = i; // Each element is its own parent initially
            rank[i] = 0;
        }
    }

    /**
     * Finds the representative (root) of the set containing element x.
     * Applies Path Compression.
     */
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path Compression
        }
        return parent[x];
    }

    /**
     * Unites the sets containing elements a and b.
     * Applies Union by Rank.
     */
    public void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            // Attach smaller rank tree under root of higher rank tree
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }
    }
    
    /**
     * Checks if two elements belong to the same set.
     */
    public boolean connected(int a, int b) {
        return find(a) == find(b);
    }
}