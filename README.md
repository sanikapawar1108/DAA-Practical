### 1️⃣ Binary Search (Recursive) – Element Finder
- **Problem:** Search for an element efficiently in a sorted array.  
- **Algorithm Type:** Divide and Conquer  
- **Approach:** Recursive Binary Search — repeatedly divides the array into halves to locate the target element.  
- **Key Concept:** Compare the target element with the middle element and eliminate half of the search space.  
- **Complexity:**  
  - Time: `O(log n)`  
  - Space: `O(log n)` (due to recursion stack)  
- **Language:** Java  
- **File:** `/BinarySearchRecursive.java`
### 2️⃣ Quick Sort – Array Sorting
- **Problem:** Sort an array of integers in ascending order using the Quick Sort algorithm.  
- **Algorithm Type:** Divide and Conquer  
- **Approach:** Selects a pivot, partitions the array around it, and recursively sorts the subarrays.  
- **Key Concept:** Efficient in-place sorting with partitioning and recursion.  
- **Complexity:**  
- Best/Average: `O(n log n)`  
- Worst: `O(n²)`  
- Space: `O(log n)` (recursive calls)  
- **Language:** Java  
- **File:** `/QuickSort.java`  
### 3️⃣ Fractional Knapsack – Resource Optimization
- **Problem:** Maximize profit when items can be divided into fractions to fit within a limited capacity.  
- **Algorithm Type:** Greedy Method  
- **Approach:** Sorts items based on value-to-weight ratio and selects items (whole or fractional) for maximum gain.  
- **Key Concept:** Take the most valuable items first based on ratio until capacity is full.  
- **Complexity:**  
- Time: `O(n log n)` (for sorting)  
- Space: `O(1)`  
- **Language:** Java  
- **File:** `/FractionalKnapsack.java`  
### 4️⃣ Optimal Merge Pattern – File Merge Cost Minimization
- **Problem:** Merge multiple sorted files into one with minimum total computation cost.  
- **Algorithm Type:** Greedy Method  
- **Approach:** Uses a Min-Heap (Priority Queue) to always merge the two smallest files first, minimizing total merge cost.  
- **Key Concept:** Merge smallest pairs first → minimal total merge time.  
- **Complexity:**  
- Time: `O(n log n)` (heap operations)  
- Space: `O(n)`  
- **Language:** Java  
- **File:** `/OptimalMergePattern.java`
### 5️⃣ Minimum Spanning Tree (Prim’s and Kruskal’s) – Network Design
- **Problem:** Connect all nodes (e.g., computers or cities) with the minimum total connection cost.  
- **Algorithm Type:** Greedy Method  
- **Approach:**  
- **Prim’s Algorithm:** Expands the MST by adding the smallest edge from visited to unvisited nodes.  
- **Kruskal’s Algorithm:** Adds edges in ascending order of weight while avoiding cycles using union-find.  
- **Key Concept:** Minimum Spanning Tree ensures connectivity with minimum total edge weight.  
- **Complexity:**  
- Prim’s (Array): `O(V²)`  
- Kruskal’s: `O(E log E)`  
- Space: `O(V + E)`  
- **Language:** Java  
- **File:** `/MSTCode.java`  
### 6️⃣ Dijkstra’s Algorithm – Shortest Path Finder
- **Problem:** Find the shortest path from a source node to all other nodes in a weighted graph.  
- **Algorithm Type:** Greedy Method  
- **Approach:** Repeatedly selects the unvisited node with the smallest tentative distance and updates its neighbors.  
- **Key Concept:** Always expand the node with the minimum cumulative distance.  
- **Complexity:**  
- Time: `O(V²)` (using adjacency matrix)  
- Space: `O(V)`  
- **Language:** Java  
- **File:** `/DijkstraAlgorithm.java`
## 👤 Student -
 - Name: Sanika Bharat Pawar 
 - Roll No : 25143077
 - Class : SYIT(Batch-I4) 
 - Course: Information Technology 
 - Subject: Design and Analysis of Algorithms