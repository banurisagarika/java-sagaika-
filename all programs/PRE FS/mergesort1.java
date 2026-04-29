import java.util.*;
public class mergesort1{
    static void mergesort(int []a,int l,int r){
        if(l>=r)
        { 
            return;
        }
        int mid=(l+r)/2;
        mergesort(a,l,mid);
        mergesort(a,mid+1,r);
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
            while(i<=mid){
            brr[k]=arr[i];
            i++;
            k++;
            }
            while(j<=ub){
                brr[k]=arr[j];
                j++; 
                k++;
            }
        
        
        for(k=lb;k<=ub;k++){
            arr[k]=brr[k];
        }
          

    }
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
}