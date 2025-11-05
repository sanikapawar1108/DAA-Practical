import java.util.PriorityQueue;

public class OptimalMergePattern {

    // Function to find minimum cost of merging files
    static int optimalMerge(int[] files) {
        // Create a min-heap (PriorityQueue)
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Add all file sizes to the heap
        for (int file : files) {
            pq.add(file);
        }

        int totalCost = 0;

        // Continue until only one file remains
        while (pq.size() > 1) {
            int first = pq.poll();  // smallest
            int second = pq.poll(); // next smallest

            int cost = first + second;
            totalCost += cost;

            // Add the merged file size back to the heap
            pq.add(cost);
        }

        return totalCost;
    }

    public static void main(String[] args) {
        int[] files = {20, 30, 10, 5};

        int minCost = optimalMerge(files);
        System.out.println("Minimum total merge cost = " + minCost);
    }
}