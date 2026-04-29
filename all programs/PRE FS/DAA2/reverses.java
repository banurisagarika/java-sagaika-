package DAA2;
import java.util.*;
class Solution{
    static void reversestring(char[] s, int l, int r){
        if(l >= r) return ; 
        char j = s[l];
        s[l] = s[r];
        s[r] = j;
        reversestring(s, l + 1, r - 1);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String w = sc.nextLine();
        char [] s =w.toCharArray();
        int left = 0;
        int right = w.length() - 1;
        reversestring(s, left, right);
        System.out.println(new String(s));
    }
    
}

// Given a string s, write a recursive function to reverse the string. 
// You are not allowed to use any built-in string manipulation functions. 

// Constraints:
// ------------
// The input string s consists of printable ASCII characters (including spaces, punctuation, etc.).
// The length of the string s is between 1 and 1000.
// You must reverse the string recursively.

// Input Format:
// --------------
// Line-1: A single string s, containing characters that need to be reversed.

// Output Format:
// --------------
// Line-1: A single string, representing the reversed input string.


// Sample Input-1: 
// ---------------
// hello

// Sample Output-1:
// -----------------
// olleh

// Sample Input-2:
// ----------------
// 12345

// Sample Output-2: 
// ----------------
// 54321

