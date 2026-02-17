package ds.graph;

import ds.heap.MinHeap;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of Kruskal's Minimum Spanning Tree (MST) Algorithm.
 */
public class Kruskal {

    /**
     * Computes the Minimum Spanning Tree (MST) of the given graph.
     * <p>Time Complexity: O(E log E)</p>
     * * @param g The input graph.
     * @return A list of edges included in the MST.
     */
    public List<Graph.Edge> computeMST(Graph g) {
        List<Graph.Edge> mstEdges = new ArrayList<>();
        int n = g.size();
        
        UnionFind uf = new UnionFind(n);
        
        // MinHeap stores <Weight, Edge>
        MinHeap<Graph.Edge> pq = new MinHeap<>();
        
        // Insert all edges into the Priority Queue
        Graph.Edge[] allEdges = g.getAllEdges();
        for (Graph.Edge edge : allEdges) {
            pq.insert(edge.weight, edge);
        }
        
        // Process edges from smallest weight to largest
        while (!pq.isEmpty()) {
            MinHeap.Entry<Graph.Edge> minEntry = pq.extractMin();
            Graph.Edge edge = minEntry.value;
            
            if (!uf.connected(edge.from, edge.to)) {
                uf.union(edge.from, edge.to);
                mstEdges.add(edge);
            }
        }
        
        return mstEdges;
    }
}