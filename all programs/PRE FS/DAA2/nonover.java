package DAA2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.nextLine().trim();
        List<String> result = new ArrayList<>();
        backtrack(inputString, 0, new ArrayList<>(), result);
        Collections.reverse(result);
        for (String combination : result) {
            System.out.println(combination);
        }
        sc.close();
    }

    private static void backtrack(String s, int start, List<String> path, List<String> results) {
        if (start == s.length()) {
            results.add(String.join("", path));
            return;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            String substring = s.substring(start, end);
            path.add("{" + substring + "}");
            backtrack(s, end, path, results);
            path.remove(path.size() - 1);
        }
    }
}

// Imagine you are working on a string manipulation project, and you need to find all possible ways to split a given string into non-overlapping substrings. 
// These substrings should be enclosed in curly braces {}, and you want to list all possible combinations of how the string can be divided.

// Write a program that takes a string as input and returns all possible ways to group non-overlapping substrings within curly braces.

// Input Format:
// ---------------
// Line-1: A single string s consisting of lowercase or uppercase letters, numbers, or punctuation.

// Output Format:
// ---------------
// Line-1 to n: Print all possible combinations of non-overlapping substrings, each combination enclosed in curly braces {}.

// Sample Input-1: 
// ---------------
// abcd

// Sample Output-1:
// ----------------
// {abcd}
// {abc}{d}
// {ab}{cd}
// {ab}{c}{d}
// {a}{bcd}
// {a}{bc}{d}
// {a}{b}{cd}
// {a}{b}{c}{d}

// Sample Input-2: 
// ----------------
// kmit

// Sample Output-2:
// -----------------
// {kmit}
// {kmi}{t}
// {km}{it}
// {km}{i}{t}
// {k}{mit}
// {k}{mi}{t}
// {k}{m}{it}
// {k}{m}{i}{t}
