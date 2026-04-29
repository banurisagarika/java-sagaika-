// 
package DAA2;
import java.util.Scanner;
public class Solution {
    public static double findMedianSortedArrays(int[] A, int[] B) {
        if (A.length > B.length) {
            return findMedianSortedArrays(B, A);
        }
        int m = A.length;
        int n = B.length;
        int totalLeft = (m + n + 1) / 2;  
        int low = 0, high = m;
        while (low <= high) {
            int partitionA = (low + high) / 2;
            int partitionB = totalLeft - partitionA;
            int maxLeftA = (partitionA == 0) ? Integer.MIN_VALUE : A[partitionA - 1];
            int minRightA = (partitionA == m) ? Integer.MAX_VALUE : A[partitionA];
            int maxLeftB = (partitionB == 0) ? Integer.MIN_VALUE : B[partitionB - 1];
            int minRightB = (partitionB == n) ? Integer.MAX_VALUE : B[partitionB];
            if (maxLeftA <= minRightB && maxLeftB <= minRightA) {
                if ((m + n) % 2 == 0) {
                    return (Math.max(maxLeftA, maxLeftB) + Math.min(minRightA, minRightB)) / 2.0;
                } else {
                    return Math.max(maxLeftA, maxLeftB);
                }
            } else if (maxLeftA > minRightB) {
                high = partitionA - 1;
            } else {
                low = partitionA + 1;
            }
        }
        throw new IllegalArgumentException("Input arrays are not sorted or valid.");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[] roseMarks = new int[m];
        int[] lotusMarks = new int[n];
        for (int i = 0; i < m; i++) {
            roseMarks[i] = sc.nextInt();
        }
        
        for (int i = 0; i < n; i++) {
            lotusMarks[i] = sc.nextInt();
        }
        double median = findMedianSortedArrays(roseMarks, lotusMarks);
        System.out.println(median);
        sc.close();
    }
}

//In a school, the 5th standard class is divided into two sections, Rose and Lotus. 
// The teacher has recorded the scores of students from both sections in their Mathematics exam. 
// The marks for both sections are provided in ascending order. 
// The task is to compute the median of the combined marks of both sections.

// You are given the number of students in each section and their respective marks. Your task is to find the median of the combined sorted marks from both sections.

// The overall run-time complexity of your solution should be O(log(min(m + n))).

// Input Format:
// -------------
// Line-1: An integer m, representing the number of students in section Rose.
// Line-2: An integer n, representing the number of students in section Lotus.
// Line-3: m space-separated integers, representing the scores of students in section Rose, sorted in ascending order.
// Line-4: n space-separated integers, representing the scores of students in section Lotus, sorted in ascending order.

// Output Format:
// --------------
// Line-1: Print a single float representing the median of the combined sorted marks from both sections.

// Constraints:
// ------------
// 0 ≤ m, n ≤ 1000
// The marks of students are in the range 0 ≤ marks ≤ 100.
// Time complexity: O(log(min(m + n)))
// Space complexity: O(1)

// Sample Input-1:
// ---------------
// 4
// 6
// 32 45 70 95
// 40 50 59 67 73 84

// Sample Output-1:
// ----------------
// 63.0

// Explanation: The combined sorted marks are: [32, 40, 45, 50, 59, 67, 70, 73, 84, 95].
// The median is 63.0.


// Sample Input-2:
// ---------------
// 5
// 6
// 10 20 30 40 50
// 35 44 60 70 80 90

// Sample Output-2:
// ----------------
// 44.0

// Explanation: The combined sorted marks are: [10, 20, 30, 35, 40, 44, 50, 60, 70, 80, 90].
// The median is 44.0.

// Sample Input-3:
// ---------------
// 4
// 6
// 3 6 8 10
// 14 17 20 33 44 55

// Sample Output-3:
// -----------------
// 15.5

// Explanation: The combined sorted marks are: [3, 6, 8, 10, 14, 17, 20, 33, 44, 55].
// The median is (10 + 14) / 2 = 15.5.


// Sample Input-4:
// ----------------
// 3
// 5
// 50 60 80
// 7 10 20 30 40

// Sample Output-4:
// ----------------
// 35.0

// Explanation: The combined sorted marks are: [7, 10, 20, 30, 40, 50, 60, 80].
// The median is 35.0.
