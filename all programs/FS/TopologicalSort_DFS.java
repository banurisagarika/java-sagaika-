import java.util.*;

class TopologicalSort {
    void dfs(List<Integer>[] adj, boolean[] visited, int node, Stack<Integer> stack) {
        visited[node] = true;
        for (int neighbor : adj[node]) {
            if (!visited[neighbor]) {
                dfs(adj, visited, neighbor, stack);
            }
        }
        stack.push(node); // After visiting all neighbors
    }

    Stack<Integer> topoSort(List<Integer>[] adj, int n) {
        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(adj, visited, i, stack);
            }
        }
        return stack;
    }
}

public class TopologicalSort_DFS {
    static void addEdge(List<Integer>[] adj, int u, int v) {
        adj[u].add(v); // u → v
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();
        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();

        System.out.println("Enter edges (from → to):");
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            addEdge(adj, u, v);
        }

        TopologicalSort ts = new TopologicalSort();
        Stack<Integer> result = ts.topoSort(adj, n);

        System.out.print("Topological Order: ");
        while (!result.isEmpty()) {
            System.out.print(result.pop() + " ");
        }
    }
}
