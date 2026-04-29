// Input: mat [4][5] = { {1, 2, 3, 4, 5}, 
// {2, 4, 5, 8, 10}, 
// {3, 5, 7, 9, 11}, 
// {1, 3, 5, 7, 9} }; 
// Output: 5 

import java.util.*;

class smallestcommonelement {
    private static boolean binarySearch(int[] arr, int low, int high, int target) {
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == target)
                return true;
            else if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid - 1;

        }
        return false;
    }

    public static int smallestCommonElement(int[][] mat) {
        if (mat.length == 1)
            return mat[0][0];
        int lastEle = mat[0][mat[0].length - 1];
        // Get each element of array 1. Compare with each element of remaining array
        // elements
        OUTER: for (int ele : mat[0]) {

            int count = 1;
            for (int i = 1; i < mat.length; i++) {
                // If the last element of first row is lesser than the first
                // element of any other row there is no common element
                if (lastEle < mat[i][0])
                    break OUTER;
                if (binarySearch(mat[i], 0, mat[i].length - 1, ele))
                    count++;
                else
                    break;
            }
            if (count == mat.length)
                return ele;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] arr = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                arr[i][j] = sc.nextInt();
        System.out.println(smallestCommonElement(arr));
    }
}