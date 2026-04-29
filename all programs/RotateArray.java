/*
 1 2 3 4 5 6 7
 4
 7 6 5 4 3 2 1
 4 5 6 7 3 2 1
 4 5 6 7 1 2 3 
 */
import java.util.*;

public class RotateArray{
    public static int[] method(int[] a,int steps){
        int n = a.length;
        steps = steps%n;
        
        reverse(a,0,n-1);
        reverse(a,0,steps-1);
        reverse(a,steps,n-1);
        
        return a;
    }
    public static void reverse(int[] a,int left,int right){
        while(left<right){
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        int steps = sc.nextInt();
        int[] result = new int[n];
        result = method(a,steps);
        for(int i=0;i<n;i++){
            System.out.print(result[i]+" ");
        }
    }
}