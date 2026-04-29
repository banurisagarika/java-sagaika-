package DAA2;

import java.util.*;
public class Solution {
    public static void main(String args[]){
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int a[]=new int[n];
       for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
       }
       mergesort(a,0,n-1);
       sc.close();
       for(int i=0;i<n;i++){
        System.out.print(a[i]+" ");
       }
    }
    static void mergesort(int []a,int l,int r){
        int mid=(l+r)/2;
        if(l<r){
        mergesort(a,l,mid);
        mergesort(a,mid+1,r);
        }
        merge(a,l,mid,r);

    }
    static void merge(int[] arr,int lb, int mid, int ub){
        int brr[]=new int[ub+1];
        int i = lb;
        int j = mid+1;
        int k = lb;
        while(i<=mid && j<=ub){
            if(arr[i]<=arr[j]){
                brr[k]=arr[i];
                i++;
                k++;
            }
            else{
                brr[k]=arr[j];
                j++;
                k++;
            }
        }
        if(i>mid){
            while(j<=ub){
                brr[k]=arr[j];
                j++;
                k++;
            }
        }
        else{
            while(i<=mid){
            brr[k]=arr[i];
            i++;
            k++;
            }
        }
        for(k=lb;k<=ub;k++){
            arr[k]=brr[k];
        }
          

    }
}



// You are given an unsorted array of integers. 
// Your task is to implement the MergeSort algorithm to sort the array in ascending order.

// MergeSort is a divide-and-conquer algorithm that:
// 	-Divides the array into two halves.
// 	-Recursively sorts the two halves.
// 	-Merges the two sorted halves to produce the final sorted array.
// 	-Your task is to write a function that sorts the given array using MergeSort.

// Input Format:
// --------------
// Line-1: An integer n (the size of the array).
// Line-2: n space-separated integers representing the elements of the array.

// Output Format:
// ---------------
// Line-1: Output the sorted array in a single line, with each element separated by a space.

// Constraints:
// ------------
// 1 ≤ n ≤ 10^5
// -10^9 ≤ arr[i] ≤ 10^9


// Sample Input-1:
// ---------------
// 6
// 12 11 13 5 6 7

// Sample Output-1:
// ----------------
// 5 6 7 11 12 13


// Sample Input-2:
// ---------------
// 5
// 10 1 2 8 5

// Sample Output-2:
// ----------------
// 1 2 5 8 10

