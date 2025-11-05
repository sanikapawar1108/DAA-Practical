import java.util.*;
class Edge {
    int src, dest, weight;
    Edge(int s, int d, int w) {
        src = s;
        dest = d;
        weight = w;
    }
}
public class MSTCode 
{
    //PRIM'S ALGORITHM
    static void prims(int[][] graph, int V) {
        int[] key = new int[V];        // Minimum edge weight to connect
        boolean[] mstSet = new boolean[V];
        int[] parent = new int[V];     // To store MST structure
        Arrays.fill(key, Integer.MAX_VALUE);
        key[0] = 0;
        parent[0] = -1; // first node is root
        for (int count = 0; count < V - 1; count++) {
            int u = minKey(key, mstSet, V);
            mstSet[u] = true;
            for (int v = 0; v < V; v++) {
                if (graph[u][v] != 0 && !mstSet[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }
        System.out.println("\nPrim's MST:");
        int total = 0;
        for (int i = 1; i < V; i++) {
            System.out.println(parent[i] + " - " + i + " : " + graph[i][parent[i]]);
            total += graph[i][parent[i]];
        }
        System.out.println("Total Cost = " + total);
    }
    static int minKey(int[] key, boolean[] mstSet, int V) {
        int min = Integer.MAX_VALUE, minIndex = -1;
        for (int v = 0; v < V; v++)
            if (!mstSet[v] && key[v] < min) {
                min = key[v];
                minIndex = v;
            }
        return minIndex;
    }
    //KRUSKAL'S ALGORITHM
    static void kruskal(int[][] graph, int V) {
        List<Edge> edges = new ArrayList<>();

        // Create edge list
        for (int i = 0; i < V; i++) {
            for (int j = i + 1; j < V; j++) {
                if (graph[i][j] != 0)
                    edges.add(new Edge(i, j, graph[i][j]));
            }}
        // Sort edges by weight
        edges.sort(Comparator.comparingInt(e -> e.weight));
        int[] parent = new int[V];
        for (int i = 0; i < V; i++) parent[i] = i;
        System.out.println("\nKruskal's MST:");
        int count = 0, total = 0;
        for (Edge e : edges) {
            int root1 = find(parent, e.src);
            int root2 = find(parent, e.dest);
            if (root1 != root2) {
                System.out.println(e.src + " - " + e.dest + " : " + e.weight);
                total += e.weight;
                union(parent, root1, root2);
                count++;
            }
            if (count == V - 1) break;
        }
        System.out.println("Total Cost = " + total);
    }
    static int find(int[] parent, int i) {
        if (parent[i] == i) return i;
        return parent[i] = find(parent, parent[i]);
    }
    static void union(int[] parent, int x, int y) {
        parent[find(parent, x)] = find(parent, y);}
    public static void main(String[] args) {
        int V = 5;
        int[][] graph = {
            {0, 2, 0, 6, 0},
            {2, 0, 3, 8, 5},
            {0, 3, 0, 0, 7},
            {6, 8, 0, 0, 9},
            {0, 5, 7, 9, 0}
        };
        prims(graph, V);
        kruskal(graph, V);
    }}
