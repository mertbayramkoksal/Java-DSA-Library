package demo;

import ds.graph.Dijkstra;
import ds.graph.Graph;
import ds.graph.Kruskal;
import java.util.List;

public class GraphDemo {

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   GRAPH ALGORITHMS TEST SUITE");
        System.out.println("===========================================\n");

        testDijkstra();
        testKruskal();
    }

    private static void testDijkstra() {
        System.out.println("------- 1. Dijkstra Shortest Path Test -------");
        // Graph g = new Graph(5); // A,B,C,D,E
        // Mapping: A=0, B=1, C=2, D=3, E=4
        Graph g = new Graph(5);

        System.out.println("[+] Building Graph (Edges from Assignment):");
        // A -> B (10)
        g.addEdge(0, 1, 10);
        // A -> C (3)
        g.addEdge(0, 2, 3);
        // C -> B (4)
        g.addEdge(2, 1, 4);
        // B -> D (1) is overridden later? Let's follow the code flow:
        g.addEdge(1, 3, 1);
        // C -> D (1) but not directed? Code said directed=false.
        // Let's assume undirected C-D (weight 1)
        g.addUndirectedEdge(2, 3, 1); // C-D
        // C -> E (2)
        g.addEdge(2, 4, 2);
        // B -> D (2) - second edge? We'll keep both or last one.
        g.addEdge(1, 3, 2);
        // D -> E (7)
        g.addEdge(3, 4, 7);
        // E -> D (9)
        g.addEdge(4, 3, 9);

        System.out.println("    Edges added successfully.");

        Dijkstra d = new Dijkstra();
        // Start from A (0)
        int[] dist = d.shortestPath(g, 0);

        System.out.println("\n[+] Shortest Distances from A (0):");
        for (int i = 0; i < dist.length; i++) {
            char label = (char)('A' + i);
            System.out.println("    " + label + " : " + dist[i]);
        }
        
        System.out.println("\nExpected Output based on similar inputs:");
        System.out.println("    A: 0, B: 7, C: 3, D: 4, E: 5");
        System.out.println();
    }

    private static void testKruskal() {
        System.out.println("------- 2. Kruskal MST Test -------");
        // Graph gk = new Graph(8); // A..H
        // A=0, B=1, C=2, D=3, E=4, F=5, G=6, H=7
        Graph gk = new Graph(8);

        System.out.println("[+] Building Graph for MST:");
        // Using addUndirectedEdge because MST works on undirected graphs
        gk.addUndirectedEdge(0, 1, 1);  // A-B (1)
        gk.addUndirectedEdge(2, 0, 7);  // C-A (7)
        gk.addUndirectedEdge(2, 1, 5);  // C-B (5)
        gk.addUndirectedEdge(2, 3, 11); // C-D (11)
        gk.addUndirectedEdge(2, 4, 9);  // C-E (9)
        gk.addUndirectedEdge(0, 3, 10); // A-D (10)
        gk.addUndirectedEdge(1, 4, 8);  // B-E (8)
        gk.addUndirectedEdge(4, 3, 3);  // E-D (3)

        // Disconnected component G-F-H
        gk.addUndirectedEdge(6, 5, 4);  // G-F (4)
        gk.addUndirectedEdge(6, 7, 6);  // G-H (6)
        gk.addUndirectedEdge(7, 5, 2);  // H-F (2)

        Kruskal k = new Kruskal();
        List<Graph.Edge> mst = k.computeMST(gk);

        System.out.println("\n[+] Minimum Spanning Tree Edges:");
        int totalWeight = 0;
        for (Graph.Edge e : mst) {
            char u = (char)('A' + e.from);
            char v = (char)('A' + e.to);
            System.out.println("    " + u + " - " + v + " (" + e.weight + ")");
            totalWeight += e.weight;
        }
        System.out.println("    Total MST Cost: " + totalWeight);
        
        System.out.println("\nExpected Edges (Order may vary):");
        System.out.println("    A-B(1), H-F(2), E-D(3), G-F(4), C-B(5), B-E(8)");
    }
}