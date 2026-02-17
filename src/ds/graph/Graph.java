package ds.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * A standard Directed Weighted Graph implementation using Adjacency Lists.
 * Vertices are identified by integers from 0 to n-1.
 */
public class Graph {

    private EdgeNode[] adj; // Adjacency list array
    private int numVertices;

    /**
     * Creates a graph with n vertices.
     * @param n Number of vertices.
     */
    public Graph(int n) {
        this.numVertices = n;
        this.adj = new EdgeNode[n];
    }

    public int size() {
        return numVertices;
    }

    /**
     * Linked list node helper for the adjacency list.
     * Renamed to EdgeNode to avoid conflict with other packages.
     */
    public static class EdgeNode {
        public Edge edge;
        public EdgeNode next;

        public EdgeNode(Edge edge, EdgeNode next) {
            this.edge = edge;
            this.next = next;
        }
    }

    /**
     * Represents a weighted edge from one vertex to another.
     */
    public static class Edge {
        public int from;
        public int to;
        public int weight;

        public Edge(int from, int to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
        
        @Override
        public String toString() {
            return String.format("%d -> %d (w:%d)", from, to, weight);
        }
    }

    /**
     * Adds a directed edge from u to v with weight w.
     * <p>Time Complexity: O(1)</p>
     */
    public void addEdge(int u, int v, int weight) {
        validateVertex(u);
        validateVertex(v);
        
        Edge newEdge = new Edge(u, v, weight);
        // Insert at the head of the list (O(1))
        EdgeNode newNode = new EdgeNode(newEdge, adj[u]);
        adj[u] = newNode;
    }
    
    /**
     * Adds an undirected edge between u and v with weight w.
     * (Adds two directed edges: u->v and v->u)
     */
    public void addUndirectedEdge(int u, int v, int weight) {
        addEdge(u, v, weight);
        addEdge(v, u, weight);
    }

    /**
     * Returns the head of the adjacency list for vertex u.
     */
    public EdgeNode getAdj(int u) {
        validateVertex(u);
        return adj[u];
    }

    /**
     * Returns all edges in the graph.
     * @return An array of all edges.
     */
    public Edge[] getAllEdges() {
        List<Edge> edgeList = new ArrayList<>();
        
        for (int i = 0; i < numVertices; i++) {
            EdgeNode current = adj[i];
            while (current != null) {
                edgeList.add(current.edge);
                current = current.next;
            }
        }
        return edgeList.toArray(new Edge[0]);
    }
    
    private void validateVertex(int v) {
        if (v < 0 || v >= numVertices) {
            throw new IllegalArgumentException("Vertex " + v + " is out of bounds (0.." + (numVertices-1) + ")");
        }
    }
}