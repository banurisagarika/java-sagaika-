/*
 Malika taught a new fun time program practice for Engineering Students.
As a part of this she has given set of N numbers, and asked the students 
to perform the operations listed below:
1. sumRange(start, end) - return the sum of numbers between the indices start and end, both are inclusive.
2. update(ind, val) - update the value at the index 'ind' to 'val'.

Your task is to solve this problem using Segment Tree concept.

Input Format:
-------------
Line-1: Two integers N and Q, size of the array(set of numbers) and query count.
Line-2: N space separated integers.
next Q lines: Three integers option, start/ind and end/val.

Output Format:
--------------
An integer result, for every sumRange query.


Sample Input:
-------------
5 5
4 2 13 3 25
1 0 4		//sumRange
1 1 3		//sumRange
2 2 18	//update
2 4 17	//update
1 0 4		//sumRange

5 5
4 2 13 3 25
1 0 4
1 1 3
2 2 18	
2 4 17
1 0 4	

Sample Output:
--------------
47
18
44

 */
import java.util.*;
public class SegmentTreeTest{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Segmenttree seg=new Segmenttree(arr,0,n-1);
        ArrayList<Integer> ans=new ArrayList<>();
        while(q-- >0){
            int qu=sc.nextInt();
            if(qu==1){
                int n1=sc.nextInt();
                int n2=sc.nextInt();
                ans.add(seg.sumRange(n1,n2));
            }
            else{
                int in=sc.nextInt();
                int val=sc.nextInt();
                seg.update(in,val);
            }
        }
        
        for(int a: ans){
          System.out.println(a);  
        }
        sc.close();
    }
    
}
class Segmenttree{
    int start,end,sum;
    private Segmenttree left,right;
    public Segmenttree(int[] arr,int start,int end){
        this.start=start;
        this.end=end;
        if(start==end){
            this.sum=arr[start];
        }
        else{
            int mid=start+(end-start)/2;
            this.left=new Segmenttree(arr,start,mid);
            this.right=new Segmenttree(arr,mid+1,end);
            this.sum=left.sum+right.sum;
        }
    }
    public void update(int in,int val){
        if(start==end){
            this.sum=val;
        }
        else{
            int mid=start+(end-start)/2;
            if(in<=mid){
                left.update(in,val);
            }
            else{
                right.update(in,val);
            }
            this.sum=left.sum+right.sum;
        }
    }
    public int sumRange(int start, int end) {
        if (this.start == start && this.end == end) 
            return this.sum;
        int mid = this.start + (this.end - this.start) / 2;
        if (end <= mid) 
            return left.sumRange(start, end);
        if (start > mid) 
            return right.sumRange(start, end);
        return left.sumRange(start, mid) + right.sumRange(mid + 1, end);
    }
    
}