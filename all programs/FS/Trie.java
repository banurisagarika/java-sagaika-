import java.util.Scanner;

class TrieNode {
    TrieNode[] childNode = new TrieNode[26]; // To store references to child nodes
    int wordCount; // Counts how many words end at this node
    boolean isEndOfWord; // Marks if a complete word ends at this node

    public TrieNode() {
        wordCount = 0;
        isEndOfWord = false;
    }
}

public class Trie {

    // Insert a string into the Trie
    static void insert(TrieNode root, String key) {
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

    static boolean isPrefixExist(TrieNode root, String prefix) {
        TrieNode currentNode = root;
    
        for (int i = 0; i < prefix.length(); i++) {
            int index = prefix.charAt(i) - 'a';
    
            // If prefix path breaks, return false
            if (currentNode.childNode[index] == null) {
                return false;
            }
    
            // Move to next character node
            currentNode = currentNode.childNode[index];
        }
    
        return true; // Prefix exists
    }

    // Search for a string in the Trie
    static boolean search(TrieNode root, String key) {
        TrieNode currentNode = root;

        for (int i = 0; i < key.length(); i++) {
            int index = key.charAt(i) - 'a';

            if (currentNode.childNode[index] == null) {
                return false;
            }

            currentNode = currentNode.childNode[index];
        }

        return currentNode.isEndOfWord;
    }

    // Delete a word from the Trie
    static boolean delete(TrieNode currentNode, String word, int index) {
        if (index == word.length()) {
            if (!currentNode.isEndOfWord)
                return false;

            currentNode.isEndOfWord = false;
            currentNode.wordCount--;
            return isEmpty(currentNode);
        }

        int charIndex = word.charAt(index) - 'a';
        TrieNode child = currentNode.childNode[charIndex];

        if (child == null)
            return false;

        boolean shouldDeleteChild = delete(child, word, index + 1);

        if (shouldDeleteChild) {
            currentNode.childNode[charIndex] = null;
            return !currentNode.isEndOfWord && isEmpty(currentNode);
        }

        return false;
    }

    // Helper function to check if node has any children
    static boolean isEmpty(TrieNode node) {
        for (int i = 0; i < 26; i++) {
            if (node.childNode[i] != null)
                return false;
        }
        return true;
    }

    // Print all words in the Trie
    static void print(TrieNode root, char[] str, int level) {
        if (root.isEndOfWord) {
            System.out.println(new String(str, 0, level));
        }

        for (int i = 0; i < 26; i++) {
            if (root.childNode[i] != null) {
                str[level] = (char) (i + 'a');
                print(root.childNode[i], str, level + 1);
            }
        }
    }

    // Main function
    public static void main(String[] args) {
        TrieNode root = new TrieNode();
        Scanner sc = new Scanner(System.in);
        char[] str = new char[100];

        System.out.println("Enter words to insert (space-separated):");
        String[] words = sc.nextLine().split(" ");

        for (String word : words) {
            insert(root, word.toLowerCase());
        }

        System.out.println("\nCurrent Trie Content:");
        print(root, str, 0);

        while (true) {
            System.out.println("\nEnter a word to search (-1 to stop): ");
            String word = sc.next();
            if (word.equals("-1")) break;

            if (search(root, word.toLowerCase())) {
                System.out.println(word + " is present");
            } else {
                System.out.println(word + " is not present");
            }
        }

        while (true) {
            System.out.println("\nEnter a word to delete (-1 to stop): ");
            String word = sc.next();
            if (word.equals("-1")) break;

            if (delete(root, word.toLowerCase(), 0)) {
                System.out.println(word + " is deleted");
            } else {
                System.out.println(word + " is not present in Trie to be deleted");
            }

            System.out.println("\nCurrent Trie Content:");
            print(root, str, 0);
        }

        sc.close();
    }
}