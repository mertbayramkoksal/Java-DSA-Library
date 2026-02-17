package ds.graph;

import ds.heap.MinHeap;
import java.util.Arrays;

/**
 * Implementation of Dijkstra's Shortest Path Algorithm.
 * Uses a MinHeap for efficient edge selection.
 */
public class Dijkstra {

    /**
     * Computes the shortest paths from a source vertex to all other vertices.
     * <p>Time Complexity: O(E log V)</p>
     * * @param g The graph.
     * @param source The starting vertex index.
     * @return An array where index i holds the shortest distance from source to i.
     */
    public int[] shortestPath(Graph g, int source) {
        int n = g.size();
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];

        // Initialize distances to Infinity
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        // MinHeap stores <Priority(Distance), VertexIndex>
        MinHeap<Integer> pq = new MinHeap<>();
        pq.insert(0, source);

        while (!pq.isEmpty()) {
            // Get the vertex with the smallest distance
            MinHeap.Entry<Integer> minEntry = pq.extractMin();
            int u = minEntry.value;

            if (visited[u]) {
                continue;
            }
            visited[u] = true;

            // Relax edges
            Graph.EdgeNode current = g.getAdj(u);
            while (current != null) {
                Graph.Edge edge = current.edge;
                int v = edge.to;
                int weight = edge.weight;

                if (!visited[v] && dist[u] != Integer.MAX_VALUE) {
                    int newDist = dist[u] + weight;
                    
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        pq.insert(dist[v], v);
                    }
                }
                current = current.next;
            }
        }
        
        return dist;
    }
}