/* A Java program to print topological sorting of a graph using indegrees

Sample Input=1:
---------------
6 //no of vertices
6 //no of edges
5 2
5 0
4 0
4 1
2 3
3 1

Sample Output-1:
----------------
4 5 2 0 3 1

Sample Input-2:
---------------
5
5
4 0
4 1
2 3
3 1
2 0

Sample Output-2:
----------------
2 4 3 0 1

*/

import java.util.*;

// Class to represent a graph
class Graph {
    // No. of vertices
    int V;

    // An Array of List which contains references to the Adjacency List of each vertex
    List<Integer> adj[];

    // Constructor
    public Graph(int V) {
        this.V = V;
        adj = new ArrayList[V];
        for (int i = 0; i < V; i++)
            adj[i] = new ArrayList<Integer>();
    }

    // Function to add an edge to graph
    public void addEdge(int u, int v) {
        adj[u].add(v);
    }

    public void topologicalSort() {
        int[] inDegree = new int[V];
        for (int u = 0; u < V; u++) {
            for (int v : adj[u]) {
                inDegree[v]++;
            }
        }
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (inDegree[i] == 0)
                queue.offer(i);
        }
        List<Integer> topoOrder = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            topoOrder.add(u);
            for (int v : adj[u]) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        if (topoOrder.size() != V) {
            System.out.println("-1");
            return;
        }
        for (int node : topoOrder) {
            System.out.print(node + " ");
        }
        System.out.println();
    }
}

class topo {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // Number of vertices
        Graph g = new Graph(n);
        int e = sc.nextInt(); // Number of edges

        for (int i = 0; i < e; i++) {
            int e1 = sc.nextInt();
            int e2 = sc.nextInt();
            g.addEdge(e1, e2);
        }

        g.topologicalSort();
    }
}