/*You are given an array of N heights. 
Your task is to find the maximum sum of any contiguous subarray of length L, 
such that all the elements in the subarray are distinct.

If no such subarray exists, return 0.

Constraints:
------------
-> A subarray is a continuous sequence of elements from the array.
-> The length of the subarray must be exactly L.
-> All elements in the subarray must be unique.

Input Format:
-------------
Line-1: Two space-separated integers N (size of the array) and L (length of the subarray).
Line-2: N space-separated integers, representing the heights array.

Output Format:
--------------
Print a single integer, representing the maximum sum of any valid subarray.
If no valid subarray exists, print 0.

Sample Input-1:
---------------
7 3
7 7 7 1 5 4 2

Sample Output-1:
----------------
13

Explanation:
------------
Valid subarrays of length 3:
[7,7,7] ❌ (invalid, repeated 7)
[7,7,1] ❌ (invalid, repeated 7)
[7,1,5] ✅ (valid, sum = 13)
[1,5,4] ✅ (valid, sum = 10)
[5,4,2] ✅ (valid, sum = 11)
The maximum valid sum is 13.

Sample Input-2:
---------------
3 3
7 7 7

Sample Output-2:
----------------
0

Explanation:
-------------
Only one subarray of length 3 exists: [7,7,7], but it contains repeated elements.
Since no valid subarray exists, return 0.
*/

import java.util.*;
class DistinctMaxOfSubarraysOfSizeK_6{
    public static boolean findDistinct(Map<Integer,Integer> m){
        for(Integer i: m.keySet()){
            if(m.get(i)>1){
                return false;
            }
        }
        return true;
    }
    
    public static int findDistinctMaxSum(int n, int k,int[] arr){
        Map<Integer,Integer> m = new HashMap<>();
        int sum = 0,maxSum = 0;
        for(int i = 0;i<k;i++){
            sum+=arr[i];
            m.put(arr[i],m.getOrDefault(arr[i],0)+1);
        }
        if(findDistinct(m) && maxSum<sum){
                maxSum = sum;
        }
        for(int i = 0;i<n-k;i++){
            sum = sum-arr[i]+arr[i+k];
            m.put(arr[i],m.get(arr[i])-1);
            m.put(arr[i+k],m.getOrDefault(arr[i+k],0)+1);
            if(findDistinct(m) && maxSum<sum){
                maxSum = sum;
            }
        }
        return maxSum;
    }
    
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int k = scan.nextInt();
        int arr[] = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = scan.nextInt();
        }
        if(k>n)
            System.out.println(0);
        else
            System.out.println(findDistinctMaxSum(n,k,arr));
            scan.close();
    }
}