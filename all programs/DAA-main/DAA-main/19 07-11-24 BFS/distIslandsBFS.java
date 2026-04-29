// You are a wedding decorator responsible for decorating a wall of size M * N using two different colored balloons. 
// The balloons can either be blue or white. 
// The blue-colored balloons form distinct shapes, where each shape consists of blue balloons connected in one of the four cardinal directions (up, down, left, or right). 
// White balloons serve as separators between blue balloon shapes.

// Blue-colored balloons are represented by the digit 1, while white-colored balloons are represented by the digit 0 in a 2D matrix. 
// Your task is to count the number of distinct shapes formed by the blue balloons on the wall.

// Two shapes are considered distinct if one shape cannot be exactly transformed into the other by shifting (translation).

// Input Format:
// -------------
// Line-1: Two space-separated integers M and N, representing the size of the wall (M rows and N columns).
// Line-2 to M: The next M lines each contain N space-separated integers, either 0 or 1, where 1 represents a blue balloon and 0 represents a white balloon.

// Output Format:
// ---------------
// Line-1: An integer representing the number of distinct shapes formed by blue balloons.

// Constraints:
// ------------
// *1 ≤ M, N ≤ 50
// *The matrix consists only of 0s and 1s.

// Sample Input-1:
// ---------------
// 4 5
// 1 1 0 0 0
// 1 1 0 0 0
// 0 0 0 1 1
// 0 0 0 1 1

// Sample Output-1:
// ----------------
// 1

// Explanation:
// ------------
// In the given input, two shapes are formed by blue balloons. However, both shapes are identical in form, so the output is 1.

// Sample Input-2:
// ---------------
// 5 5
// 1 1 0 1 1
// 1 0 0 0 1
// 0 0 0 0 0
// 1 0 0 0 1
// 1 1 0 1 1

// Sample Output-2:
// ----------------
// 4

// Explanation:
// -------------
// There are four distinct shapes formed by the blue balloons.

// import java.util.*;
// public class distIslandsBFS{
//     public static String distIslands(int[][] grid, Queue<int[]> queue,int n, int m){
//         StringBuilder sb = new StringBuilder();
//         int[] neighbourRow = {-1,0,1,0};
//         int[] neighbourCol = {0,1,0,-1};
//         char[] direction = {'l','t','r','d'};

//         while(!queue.isEmpty()){
//             int[] top = queue.poll();
//             int r = top[0];
//             int c = top[1];
            
//             for(int i = 0;i<4;i++){
//                 int nr = r+neighbourRow[i];
//                 int nc = c+neighbourCol[i];
//                 if(nr>=0 && nr<n && nc>=0 && nc<m && grid[nr][nc]==1){
//                     grid[nr][nc] = 0;
//                     queue.offer(new int[]{nr,nc});
//                     sb.append(direction[i]);
//                 }
//                 else{
//                     sb.append('b');
//                 }
//             }
//         }
//         return sb.toString();
//     }
//     public static HashSet<String> islands(int[][] grid, int n, int m, Queue<int[]> queue){
//         HashSet<String> set = new HashSet<>();
//         for(int i = 0;i<n;i++){
//             for(int j = 0;j<m;j++){
//                 if(grid[i][j] == 1){
//                     queue.offer(new int[]{i,j});
//                     grid[i][j] = 0;
//                     set.add(distIslands(grid, queue, n, m));
//                 }
//             }
//         }
//         return set;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int m = sc.nextInt();
//         int[][] grid = new int[n][m];
//         for(int i = 0;i<n;i++){
//             for(int j = 0;j<m;j++){
//                 grid[i][j] = sc.nextInt();
//             }
//         }
//         Queue<int []> queue = new LinkedList<>();
        
//         HashSet<String> set = islands(grid,n,m,queue);
        
//         System.out.println(set.size());
//         sc.close();
//     }
// }




import java.util.LinkedList;
import java.util.HashSet;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

class NumberOfDistinctIslands {
    final int WATER = 0, LAND = 1;
    int m, n;
    int baseRow, baseCol;
    int[][] grid;
    final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int numDistinctIslands(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        Set<String> shapes = new HashSet<>();
        this.grid = grid;

        // Find each island
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] == WATER) continue;
                baseRow = row;
                baseCol = col;
                StringBuilder sb = new StringBuilder();
                bfs(row, col, sb);
                shapes.add(sb.toString());
            }
        }

        // Return unique islands
        return shapes.size();
    }

    private void bfs(int row, int col, StringBuilder sb) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{row, col});
        grid[row][col] = WATER;

        // Perform BFS
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            sb.append((cur[0] - baseRow) + "," + (cur[1] - baseCol) + " ");
            // Add all its neighbors (all 4 directions)
            for (int[] d : DIRECTIONS) {
                int curRow = cur[0] + d[0];
                int curCol = cur[1] + d[1];
                if (validPosition(curRow, curCol)) {
                    queue.add(new int[]{curRow, curCol});
                    grid[curRow][curCol] = WATER;
                }
            }
        }
    }

    private boolean validPosition(int row, int col) {
        if (row < 0 || col < 0 || row >= m || col >= n) return false;
        if (grid[row][col] == WATER) return false;
        return true;
    }

    public static void main(String[] args) {
        NumberOfDistinctIslands t = new NumberOfDistinctIslands();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 2D matrix row size: ");
        int x = sc.nextInt();
        System.out.println("Enter 2D matrix column size: ");
        int y = sc.nextInt();

        System.out.println("Enter 2D matrix elements: ");
        int[][] matrix = new int[x][y];
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Number of Distinct Islands: " + t.numDistinctIslands(matrix));
        sc.close();
    }
}
