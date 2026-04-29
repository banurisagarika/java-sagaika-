package DAA2;

import java.util.*;
class Solution{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int x = sc.nextInt();
        pairs(arr,x);
    }
    public static void pairs(int arr[],int x){
        for(int i=0;i<arr.length;i++){
            int k = x+arr[i];
            boolean a = binarysearch(arr,k);
            if(a){
                System.out.println(arr[i]+" " + k);
            }
        }
    }
    public static boolean binarysearch(int arr[],int x){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==x){
                return true;
            }
            else if(arr[mid]>x){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return false;
    }
}

