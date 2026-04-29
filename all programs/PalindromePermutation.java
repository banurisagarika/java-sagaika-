/*AlphaCipher is a string formed from another string by rearranging its letters

You are given a string S.
Your task is to check, can any one of the AlphaCipher is a palindrome or not.

Input Format:
-------------
A string S

Output Format:
--------------
Print a boolean value.


Sample Input-1:
---------------
carrace

Sample Output-1:
----------------
true


Sample Input-2:
---------------
code

Sample Output-2:
----------------
false */
import java.util.*;
class PalindromePermutation{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        System.out.print(func(s));
        sc.close();
    }
    static boolean func(String s){
        int bm=0;
        for(char c:s.toCharArray()){
            int ch=c-'a';
            bm=bm^(1<<ch);
        }
        if(bm==0){
            return true;
        }
        else if((bm &(bm-1))==0){
            return true;
        }
        else{
            return false;
        }
    }
}