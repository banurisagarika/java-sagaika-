// import java.util.*;

// public class indexpairs {
    
//     static class TrieNode {
//         Map<Character, TrieNode> children = new HashMap<>();
//         boolean isWord = false;
//     }

//     static void insert(TrieNode root, String word) {
//         TrieNode curr = root;
//         for (char ch : word.toCharArray()) {
//             curr = curr.children.computeIfAbsent(ch, k -> new TrieNode());
//         }
//         curr.isWord = true;
//     }

//     static void searchFromIndex(String str, int start, TrieNode root, List<int[]> result) {
//         TrieNode curr = root;
//         for (int i = start; i < str.length(); i++) {
//             char ch = str.charAt(i);
//             if (!curr.children.containsKey(ch)) {
//                 break;
//             }
//             curr = curr.children.get(ch);
//             if (curr.isWord) {
//                 result.add(new int[]{start, i});
//             }
//         }
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         String[] words = sc.nextLine().split(" ");

//         TrieNode root = new TrieNode();
//         for (String word : words) {
//             insert(root, word);
//         }

//         List<int[]> result = new ArrayList<>();
//         for (int i = 0; i < str.length(); i++) {
//             searchFromIndex(str, i, root, result);
//         }

//         result.sort((a, b) -> {
//             if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
//             return Integer.compare(a[1], b[1]);
//         });

//         for (int[] pair : result) {
//             System.out.println(pair[0] + " " + pair[1]);
//         }
//     }
// }


/*
An 8th standard student has been assigned a task as part of punishment for his mistake.

The task is, there is an input string STR(without any space) and an array of 
strings words[]. Print all the pairs of indices [s, e] where s, e are starting 
index and ending index of every string in words[] in the input string STR.

Note: Print the pairs[s, e] in sorted order.
(i.e., sort them by their first coordinate, and in case of ties sort them by 
their second coordinate).

Input Format
------------
Line-1: string STR(without any space)
Line-2: space separated strings, words[]

Output Format
-------------
Print the pairs[s, e] in sorted order.


Sample Input-1:
---------------
thekmecandngitcolleges
kmec ngit colleges

Sample Output-1:
----------------
3 6
10 13
14 21


Sample Input-2:
---------------
xyxyx
xyx xy

Sample Output-2:
----------------
0 1
0 2
2 3
2 4

Explanation: 
------------
Notice that matches can overlap, see "xyx" is found at [0,2] and [2,4].


Sample Input-3:
---------------
kmecngitkmitarecsecolleges
kmit ngit kmec cse

Sample Output-3:
----------------
0 3
4 7
8 11
15 17
 
*/

import java.util.*;

class TrieNode {
  TrieNode[] childNode = new TrieNode[26]; // To store references to child nodes
  int wordCount; // Counts how many words end at this node
  boolean isEndOfWord; // Marks if a complete word ends at this node

  public TrieNode() {
    wordCount = 0;
    isEndOfWord = false;
  }
}

class Trie {

  // Insert a string into the Trie
  void insert(TrieNode root, String key) {
    TrieNode currentNode = root;

    for (int i = 0; i < key.length(); i++) {
      int index = key.charAt(i) - 'a';

      if (currentNode.childNode[index] == null) {
        currentNode.childNode[index] = new TrieNode();
      }

      currentNode = currentNode.childNode[index];
    }

    currentNode.isEndOfWord = true;
    currentNode.wordCount++;
  }

  // Search for a string in the Trie "thestoryofleetcodeandme"
  List<int[]> solve(TrieNode root, String text) {
    List<int[]> ans = new ArrayList<>();

    for (int i = 0; i < text.length(); i++) {
      TrieNode current = root;
      for (int j = i; j < text.length(); j++) {
        int idx = text.charAt(j) - 'a';
        if (current.childNode[idx] == null)
          break;
        current = current.childNode[idx];
        if (current.isEndOfWord) {
          ans.add(new int[] { i, j });
        }
      }
    }

    return ans;
  }
}

public class indexpairs {
  public static void main(String[] args) {
    String text = "thestoryofleetcodeandme";
    String[] words = { "story", "fleet", "leetcode" };

    Trie tri = new Trie();
    TrieNode root = new TrieNode();

    for (String w : words) {
      tri.insert(root, w);
    }

    List<int[]> res = tri.solve(root, text);
    for (int[] arr : res) {
      System.out.print(Arrays.toString(arr) + " ");
    }

  }
}