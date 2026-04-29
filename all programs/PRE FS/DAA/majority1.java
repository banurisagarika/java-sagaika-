package DAA;
import java.util.*;

class majority1{
    static int majority(int arr[],int l,int r)
    {
        
        if(l==r)
        {
            return arr[l];
        }
        int m=(l+r)/2;
        int lm=majority(arr,l,m);
        int rm=majority(arr,m+1,r);
        int leftc=countinrange(arr,lm,l,m);
        int rightc=countinrange(arr,rm,m+1,r);
        int count=leftc>rightc?lm:rm;
        return count;
    }
    static int countinrange(int arr[],int e,int l,int r)
    {
        int c=0;
        while(l<=r)
        {
            if(e==arr[l])
            {
                c++;
            }
            l++;
        }
        return c;
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int m =majority(arr,0,n-1);
        System.out.println(m);
        sc.close();
    }
}
// Given an array nums of size n, return the majority element. 
// The majority element is the element that appears more than ⌊n / 2⌋ times.

// You may assume that the majority element always exists in the array.

// Input Format:
// --------------
// Line-1: An integer n (the size of the array).
// Line-2: n space-separated integers representing the elements of the array.

// Output Format:
// --------------
// Line-1: Output a single integer, the majority element.

// Constraints:
// -------------
// 1 ≤ n ≤ 5 * 10^4
// -10^9 ≤ nums[i] ≤ 10^9


// Sample Input-1:
// ---------------
// 3
// 3 2 3

// Sample Output-1:
// ----------------
// 3

// Explanation:
// The number 3 appears more than n/2 times, so it is the majority element.

// Sample Input-2:
// ---------------
// 7
// 2 2 1 1 1 2 2

// Sample Output-2:
// ----------------
// 2

// Explanation:
// The number 2 appears 4 times, which is more than n/2 = 3.5, so it is the majority element.

