

import java.util.*;
public class Solution {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int pow=sc.nextInt();
        float h=power(n,pow);
        System.out.println(h);
    }
    public static float power(int x, int y){
        if(y==0) return 1;
        float z=power(x,y/2);
        if(y%2==0){
            return z*z;
        }
        else{
            if(y>0){
                return x*z*z;
            }
            else{
                return z*z/x;
            }
        }
    }
}



//<!-- A school kid named John Doe, wants to find the value of N^P
// Pth power of a number N.

// You will be given two integers N and P.
// Your task is to help John Doe to find the value of N^P.

// NOTE:
// ---------
// Value of N and P can be both positive and negative

// Input Format:
// -------------
// Line-1: Two integers N and P, where N is the number and P is the power

// Output Format:
// --------------
// Line-1: Print a float number, N power P


// Sample Input-1:
// ---------------
// 3 2

// Sample Output-1:
// ----------------
// 9.000000


// Sample Input-2:
// ---------------
// 2 -3

// Sample Output-2:
// ----------------
// 0.125000 -->