
import java.util.*;
public class KthSmallestSubarraySum_7{
        public static int findkth(int[] arr,int k){
            int n = arr.length;
            int minval = Integer.MAX_VALUE;
            int maxval = 0;
            for(int i=0;i<n;i++){
                minval = Math.min(minval,arr[i]);
                maxval += arr[i];
            }
            
            while(minval < maxval){
                int mid = (minval + maxval)/2;
                if(count(arr,mid)>=k){
                    maxval = mid;
                }
                else{
                    minval = mid+1;
                }
            }
            return minval;
        }
        
        public static int count(int[] arr,int target){
            int left = 0;
            int right = 0;
            int sum = 0;
            int count = 0;
            while(right < arr.length){
                sum += arr[right];
                while(sum > target){
                    sum -= arr[left++];
                }
                count += (right-left+1);
                right++;
            }
            return count;
        }
        public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int answer = findkth(arr,k);
        System.out.println(answer);
    }
}