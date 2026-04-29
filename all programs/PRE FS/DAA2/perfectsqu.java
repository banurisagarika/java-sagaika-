package DAA2;

import java.util.*;
class Solution{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(binarysearch(n));

    }
    public static long perfect(long n){
        return n*n ;
    }
    public static boolean binarysearch(int n){
        int l=1;
        int r=n;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(perfect(mid)==n){
                 return true;
            }
            else if(perfect(mid)>n){
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return false;
    }
    
}

