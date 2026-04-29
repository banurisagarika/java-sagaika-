/* 
You are given an array consisting of N integers, and an integer, K. 
Your task is to determine the minimum element in subarrays of size K.

Sample Input1:
--------------
5
10 12 14 11 15
3

Sample Output1:
---------------
10 11 11

Sample Input2:
--------------
5
5 2 1 1 1
4

Sample Output2:
---------------
1 1

*/





import java.util.*;
class SmallestElement_2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        func(arr,n,k);
        sc.close();
    }
    static void func(int[] arr,int n,int k){
        ArrayList<Integer> ls=new ArrayList<>();
        int minimum=Integer.MAX_VALUE;
        for(int i=0;i<k;i++){
            ls.add(arr[i]);
        }
         minimum=Collections.min(ls);
        System.out.print(minimum+" ");
        for(int i=k;i<n;i++){
            ls.remove(0);
            ls.add(arr[i]);
            minimum=Collections.min(ls);
            System.out.print(minimum+" ");
        }
        
    }
    
}

//  for(int i=0; i<n-k+1; i++){
//             int mini=arr[i];
//             for(int j=i; j<i+k; j++){
//                 if(arr[j]<mini){
//                     mini = arr[j];
//                     }
//                 }
//             System.out.print(mini+" ");
//             }
