// Balbir singh is working with Binary Trees.
// The elements of the tree is given in the level order format.
// Balbir is looking the tree from right side. 
// So, he can view only rightmost nodes only (one node per level).

// You will be given the root of the binary tree.
// Your task is to find the nodes which can be viewed by Balbir from right side.
// And print the nodes from top to bottom order.

// Your task is to implement the class Solution:
// 	- public List<Integer> rightSideView(BinaryTreeNode root):
// 	return the list of node values.
	
// NOTE: 
// Please do consider the node with data=-1 as null node in the given trees.

// Input Format:
// -------------
// Space separated integers, elements of the tree.

// Output Format:
// --------------
// Print a boolean value.

// Sample Input-1:
// ---------------
// 1 2 3 5 -1 -1 5

// Sample Output-1:
// ----------------
// [1, 3, 5]

// Sample Input-2:
// ---------------
// 3 2 4 3 2

// Sample Output-2:
// ----------------
// [3, 4, 2]

import java.util.*;

// Binary Tree Node Class
class BinaryTreeNode {
    public int data;
    public BinaryTreeNode left, right;

    public BinaryTreeNode(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

class Solution {
    // Method to get the right side view of the binary tree
    public List<Integer> rightSideView(BinaryTreeNode root) {
        List<Integer> arr = new ArrayList<>();
        if (root == null) {
            return arr; // Return empty list if tree is empty
        }

        Queue<BinaryTreeNode> queue = new LinkedList<>();
        queue.offer(root); // Start with the root node
        
        // Perform level-order traversal
        while (!queue.isEmpty()) {
            int size = queue.size(); // Number of nodes at the current level
            int rightmostNode = -1;

            // Process all nodes at the current level
            for (int i = 0; i < size; i++) {
                BinaryTreeNode currentNode = queue.poll();

                // Update the rightmost node at this level
                if (currentNode != null) {
                    rightmostNode = currentNode.data;
                }

                // Add child nodes to the queue for the next level
                if (currentNode.left != null && currentNode.left.data != -1) {
                    queue.offer(currentNode.left);
                }
                if (currentNode.right != null && currentNode.right.data != -1) {
                    queue.offer(currentNode.right);
                }
            }

            // Add the rightmost node of this level to the result
            arr.add(rightmostNode);
        }

        return arr;
    }
}

public class RightSideViewBFS {
    static BinaryTreeNode root;

    // Method to insert a new node into the binary tree
    void insert(BinaryTreeNode temp, int key) {
        if (temp == null) {
            temp = new BinaryTreeNode(key);
            return;
        }

        Queue<BinaryTreeNode> q = new LinkedList<>();
        q.add(temp);

        // Do level order traversal until we find an empty place for the new node
        while (!q.isEmpty()) {
            temp = q.poll();

            if (temp.left == null) {
                temp.left = new BinaryTreeNode(key);
                break;
            } else {
                q.add(temp.left);
            }

            if (temp.right == null) {
                temp.right = new BinaryTreeNode(key);
                break;
            } else {
                q.add(temp.right);
            }
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        RightSideViewBFS ln = new RightSideViewBFS();
        Solution sol = new Solution();

        // Read input and build the tree
        String str[] = sc.nextLine().split(" ");
        root = new BinaryTreeNode(Integer.parseInt(str[0])); // Root node
        for (int i = 1; i < str.length; i++) {
            int value = Integer.parseInt(str[i]);
            if (value != -1) {  // Only insert valid nodes (skip -1 values)
                ln.insert(root, value);
            }
        }

        // Call the solution method to get the right side view and print the result
        System.out.println(sol.rightSideView(root));
        sc.close();
    }
}
