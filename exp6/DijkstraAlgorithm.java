import java.util.*;

public class DijkstraAlgorithm {
    static final int V = 6; // number of vertices

    // Function to find vertex with minimum distance
    int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE, minIndex = -1;

        for (int v = 0; v < V; v++) {
            if (!visited[v] && dist[v] <= min) {
                min = dist[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    // Function to print the shortest path result
    void printSolution(int[] dist, int src) {
        System.out.println("Vertex \t Distance from Source " + src);
        for (int i = 0; i < V; i++)
            System.out.println(i + " \t\t " + dist[i]);
    }

    // Dijkstra’s algorithm implementation
    void dijkstra(int[][] graph, int src) {
        int[] dist = new int[V];
        boolean[] visited = new boolean[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {
            int u = minDistance(dist, visited);
            visited[u] = true;

            for (int v = 0; v < V; v++) {
                if (!visited[v] && graph[u][v] != 0 &&
                    dist[u] != Integer.MAX_VALUE &&
                    dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        printSolution(dist, src);
    }

    public static void main(String[] args) {
        int[][] graph = {
            {0, 4, 0, 0, 0, 0},
            {4, 0, 8, 0, 0, 0},
            {0, 8, 0, 7, 2, 4},
            {0, 0, 7, 0, 9, 14},
            {0, 0, 2, 9, 0, 10},
            {0, 0, 4, 14, 10, 0}
        };

        DijkstraAlgorithm t = new DijkstraAlgorithm();
        t.dijkstra(graph, 0); // Source vertex = 0
    }
}
