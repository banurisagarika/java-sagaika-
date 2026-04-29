/*Given two integer arrays nums1 and nums2, return an array of their 
intersection
. Each element in the result must be unique and you may return the result in any order.

 

Example 1:

Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2]
Example 2:

Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [9,4]
Explanation: [4,9] is also accepted.*/

import java.util.*;

public class intersection_of2arr {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        List<Integer> inter=new ArrayList<>();
        int i=0,j=0;
        while(i<n1&&j<n2)
        {
            if(nums1[i]==nums2[j])
            {
                inter.add(nums1[i]);
                i++;
                j++;
            }
            else if(nums1[i]>nums2[j])
            {
                j++;
            }
            else 
            {
                i++;
            }
        }
        // for(int k=0;k<inter.length;k++)
        // {
        //    System.out.println(inter[k]); 
        // }
        //System.out.println(inter);  //cannot print inter directly because the function is int[] so converting List<Integer> in to int[]

        int[] result = new int[inter.size()];
        for (int k = 0; k < inter.size(); k++) {
            result[k] = inter.get(k);
        }
        
        return result;

    }

    static int fill(int[] arr)
    {
        int n=arr.length;
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
    }
    public static void main(String[] args) {  
        Scanner sc=new Scanner(System.in);
        int n1= sc.nextInt(); 
        int n2= sc.nextInt();
        int nums1[]=new int[n1]; 
        int nums2[]=new int[n2];
        //enter array
        fill(nums1);
        fill(nums2); 
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        intersection(nums1,nums2);
}
}