package DAA2;
import java.util.*;
class Solution{
    public static boolean isPalindrome(int i,String j,int n){
        if(n<i) return true;
        if(j.charAt(i)!= j.charAt(n)) return false;
        return isPalindrome(i+1,j,n-1);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String res=sc.next();
        int n=res.length();
        boolean h=isPalindrome(0,res,n-1);
        System.out.println(h);
    }
}


// In your English exam, there is a question that asks you to check whether a given string is a palindrome. Using your programming skills, you need to write a program that prints True if the string is the same when reversed, and False otherwise.

// A palindrome is a word, phrase, or sequence that reads the same backward as forward.

// Input Format:
// --------------
// Line-1: A single string str, which may contain lowercase letters.

// Output Format:
// ---------------
// Line-1: Print True if the string is a palindrome, otherwise print False.

// Constraints:
// ------------
// The string can contain up to 1000 characters.


// Sample Input-1: 
// ---------------
// liril

// Sample Output-1: 
// ----------------
// True

// Sample Input-2: 
// ---------------
// genesis

// Sample Output-2: 
// ----------------
// False