/*Given an integer array of nums and an integer window size X, 
return true if there are duplicate values (nums[i]== nums[j])in that Window(X)
X size is always <= abs(i - j) where i and j are two distinct indices of array.

Input Format:
-------------
Line-1: An integer N, Array Size
Line-2: Space separated integers, array elements
Line-3: An integer X, window size

Output Format:
--------------
Line-1: Booelan value, true/false


Sample Input-1:
---------------
4
1 2 3 1  
3 

Sample Output-1: 
----------------
false

Sample Input-2:
---------------
6
1 2 3 3 2 3
2

Sample Output-2: 
----------------
true */

import java.util.*;
public class DuplicateWindow_4 {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n= sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int k=sc.nextInt();
    System.out.print(func(arr,n,k));
    sc.close();
  } 
    static boolean func(int[] arr,int n,int k){
        HashSet<Integer> h=new HashSet<>();
        for(int i=0;i<k;i++){
            if(h.contains(arr[i])){
                return true;
            }
            h.add(arr[i]);
        }
        
        for(int i=k;i<n;i++){
            h.remove(arr[i-k]);
            if(h.contains(arr[i])){
                return true;
            }
            h.add(arr[i]);
        }
        return false;
    }
}
/* 
lahari method
Given an integer array of nums and an integer window size X, 
return true if there are duplicate values (nums[i]== nums[j])in that Window(X)
X size is always <= abs(i - j) where i and j are two distinct indices of array.

Input Format:
-------------
Line-1: An integer N, Array Size
Line-2: Space separated integers, array elements
Line-3: An integer X, window size

Output Format:
--------------
Line-1: Booelan value, true/false


Sample Input-1:
---------------
4
1 2 3 1  
3 

Sample Output-1: 
----------------
false

Sample Input-2:
---------------
6
1 2 3 3 2 3
2

Sample Output-2: 
----------------
true
*/

// import java.util.*;
// class dupli{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n=sc.nextInt();
//         int a[]=new int[n];
//         for(int i=0;i<n;i++){
//             a[i]=sc.nextInt();
//         }
//         int k=sc.nextInt();
//         System.out.print(dup(n,a,k));
//     }
//     static boolean dup(int n,int[] a, int k){
//         Set<Integer> s=new HashSet<>();
//         for(int i=0;i<k;i++){
//             if(!s.add(a[i])){
//                 return true;
//             }
//         }
//         for(int i=k;i<n;i++){
//             s.remove(a[i-k]);
//             if(!s.add(a[i])){
//                 return true;
//             }
//         }
//         return false;
//     }
// }