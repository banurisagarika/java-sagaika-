import java.util.*;

// Using Recursion 
class ReverseString {
    public void helper(char[] s, int left, int right) {
        if (left >= right)
            return;
        char tmp = s[left];
        s[left++] = s[right];
        s[right--] = tmp;
        helper(s, left, right);
    }

    public void reverseString(char[] s) {
        helper(s, 0, s.length - 1);
    }

    // hello world genesis kmit ngit
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String[] s = sc.nextLine().split(" ");
        for (int i = 0; i < s.length; i++) {
            char[] data = s[i].toCharArray();
            new ReverseString().reverseString(data);
            System.out.println(data);
        }
    }
}