import java.util.Scanner;

public class CountSubstrings {
    public int countLetters(String s) {
        int sum = 0; // Total count of substrings
        int count = 1; // Count consecutive characters
        
        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                count = 1;
            }
            sum += count; // Add the count to the total
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.next();
        System.out.println("Count of substrings: " + new CountSubstrings().countLetters(s));
        sc.close();
    }
}
