import java.util.*;

class Graph {
    static int time = 0;
    int V;
    List<Integer> adj[];  // <-- As you requested (Array of Lists)

    // Constructor
    public Graph(int V) {
        this.V = V;
        adj = new ArrayList[V];
        for (int i = 0; i < V; i++)
            adj[i] = new ArrayList<>();
    }

    // Function to add an undirected edge
    public void addEdge(int u, int v) {
        adj[u].add(v);
        adj[v].add(u);
    }

    // DFS utility function to find articulation points
    void APUtil(int u, boolean[] visited, int[] disc, int[] low, int parent, boolean[] isAP) {
        int children = 0;
        visited[u] = true;
        disc[u] = low[u] = ++time;

        for (int v : adj[u]) {
            if (!visited[v]) {
                children++;
                APUtil(v, visited, disc, low, u, isAP);
                low[u] = Math.min(low[u], low[v]);

                if (parent != -1 && low[v] >= disc[u])
                    isAP[u] = true;
            } else if (v != parent) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        if (parent == -1 && children > 1)
            isAP[u] = true;
    }

    // Main function to find all articulation points
    void findArticulationPoints() {
        boolean[] visited = new boolean[V];
        int[] disc = new int[V];
        int[] low = new int[V];
        boolean[] isAP = new boolean[V];
        time = 0;

        for (int u = 0; u < V; u++) {
            if (!visited[u])
                APUtil(u, visited, disc, low, -1, isAP);
        }

        System.out.println("Articulation Points:");
        boolean found = false;
        for (int u = 0; u < V; u++) {
            if (isAP[u]) {
                System.out.print(u + " ");
                found = true;
            }
        }
        if (!found)
            System.out.println("None");
        else
            System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int V = sc.nextInt(); // Number of vertices
        int E = sc.nextInt(); // Number of edges

        Graph g = new Graph(V);

        for (int i = 0; i < E; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            g.addEdge(u, v);
        }

        g.findArticulationPoints();
    }
}
