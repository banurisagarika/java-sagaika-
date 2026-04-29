import java.util.*;

class TrieNode {
    TrieNode[] childNode = new TrieNode[26];
    int wordCount;
    boolean isEndOfWord;

    public TrieNode() {
        wordCount = 0;
        isEndOfWord = false;
    }
}

public class longestword {
    static void insert(TrieNode root, String key) {
        TrieNode currentNode = root;
        for (int i = 0; i < key.length(); i++) {
            int index = key.charAt(i) - 'a';
            if (currentNode.childNode[index] == null)
                currentNode.childNode[index] = new TrieNode();
            currentNode = currentNode.childNode[index];
        }
        currentNode.isEndOfWord = true;
        currentNode.wordCount++;
    }

    static boolean isAllPrefixesExist(TrieNode root, String word) {
        TrieNode currentNode = root;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            currentNode = currentNode.childNode[index];
            if (currentNode == null || !currentNode.isEndOfWord)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TrieNode root = new TrieNode();

        System.out.println("Enter words (space-separated):");
        String[] words = sc.nextLine().toLowerCase().split(" ");

        for (String word : words)
            insert(root, word);

        String res = "";
        for (String word : words) {
            if (isAllPrefixesExist(root, word)) {
                if (word.length() > res.length() || (word.length() == res.length() && word.compareTo(res) < 0)) {
                    res = word;
                }
            }
        }

        System.out.println("Longest word with all prefixes: " + res);
        sc.close();
    }
}