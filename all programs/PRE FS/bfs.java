// import java.util.*;
// class Solution {
//     // Function to return Breadth First Traversal of given graph.
//     public ArrayList<Integer> bfsOfGraph(int V, 
//     ArrayList<ArrayList<Integer>> adj) {
        
//         ArrayList < Integer > bfs = new ArrayList < > ();
//         boolean vis[] = new boolean[V];
//         Queue < Integer > q = new LinkedList < > ();

//         q.add(0);
//         vis[0] = true;

//         while (!q.isEmpty()) {
//             Integer node = q.poll();
//             bfs.add(node);

//             // Get all adjacent vertices of the dequeued vertex s
//             // If a adjacent has not been visited, then mark it
//             // visited and enqueue it
//             for (Integer it: adj.get(node)) {
//                 if (vis[it] == false) {
//                     vis[it] = true;
//                     q.add(it);
//                 }
//             }
//         }

//         return bfs;
//     }
    
//     public static void main(String args[]) {

//         ArrayList < ArrayList < Integer >> adj = new ArrayList < > ();
//         for (int i = 0; i < 5; i++) {
//             adj.add(new ArrayList < > ());
//         }
//         adj.get(0).add(1);
//         adj.get(1).add(0);
//         adj.get(0).add(4);
//         adj.get(4).add(0);
//         adj.get(1).add(2);
//         adj.get(2).add(1);
//         adj.get(1).add(3);
//         adj.get(3).add(1);
        
//         Solution sl = new Solution(); 
//         ArrayList < Integer > ans = sl.bfsOfGraph(5, adj);
//         int n = ans.size(); 
//         for(int i = 0;i<n;i++) {
//             System.out.print(ans.get(i)+" "); 
//         }
//     }
// }






import java.util.*;
class Graph {
    private int numVertices; 
    private LinkedList<Integer>[] adjList;
     // Constructor to initialize the graph
    public Graph(int numVertices) {
        this.numVertices = numVertices;
        adjList = new LinkedList[numVertices];
        for (int i = 0; i < numVertices; i++) {
            adjList[i] = new LinkedList<>();
        }
    }
    // Method to add an edge to the graph
    public void addEdge(int source, int destination) {
        adjList[source].add(destination);
    }

    // Breadth-First Search (BFS) method
    public void BFS(int startVertex) {
        boolean[] visited = new boolean[numVertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[startVertex] = true;
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            int currentVertex = queue.poll();
            System.out.print(currentVertex + " ");

            for (int neighbor : adjList[currentVertex]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
    }
}

// Main class to test the graph BFS
class bfs {
    public static void main(String[] args) {
        Graph graph = new Graph(5);

        // Adding edges to the graph
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        
        System.out.println("Breadth-First Traversal (starting from vertex 0):");
        graph.BFS(0); // Starting BFS traversal from vertex 0
    }
}

