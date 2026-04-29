package DAA2;

import java.util.*;
class Solution{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int l=0;
        int r=n;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(stairs(mid)>n){
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        System.out.println(r);
    }
    public static long stairs(long n){
        return(n*(n+1))/2 ;
    }
}
