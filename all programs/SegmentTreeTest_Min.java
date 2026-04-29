import java.util.*;

public class SegmentTreeTest_Min {
    class Tree {
        int start, end, sum, min, max;
        Tree left, right;

        Tree(int start, int end) {
            this.start = start;
            this.end = end;
            this.sum = 0;
            this.min = Integer.MAX_VALUE;
            this.max = Integer.MIN_VALUE;
        }
    }

    Tree root;

    public SegmentTreeTest_Min(int[] a) {
        root = buildTree(a, 0, a.length - 1);
    }

    private Tree buildTree(int[] a, int start, int end) {
        if (start > end) return null;
        Tree node = new Tree(start, end);
        if (start == end) {
            node.sum = node.min = node.max = a[start];
        } else {
            int mid = (start + end) / 2;
            node.left = buildTree(a, start, mid);
            node.right = buildTree(a, mid + 1, end);
            node.sum = node.left.sum + node.right.sum;
            node.min = Math.min(node.left.min, node.right.min);
            node.max = Math.max(node.left.max, node.right.max);
        }
        return node;
    }

    public int sumRange(int i, int j) {
        return sumRange(root, i, j);
    }

    private int sumRange(Tree node, int start, int end) {
        if (node == null || start > node.end || end < node.start) return 0;
        if (start <= node.start && end >= node.end) return node.sum;
        return sumRange(node.left, start, end) + sumRange(node.right, start, end);
    }

    public int minRange(int i, int j) {
        return minRange(root, i, j);
    }

    private int minRange(Tree node, int start, int end) {
        if (node == null || start > node.end || end < node.start) return Integer.MAX_VALUE;
        if (start <= node.start && end >= node.end) return node.min;
        return Math.min(minRange(node.left, start, end), minRange(node.right, start, end));
    }

    public int maxRange(int i, int j) {
        return maxRange(root, i, j);
    }

    private int maxRange(Tree node, int start, int end) {
        if (node == null || start > node.end || end < node.start) return Integer.MIN_VALUE;
        if (start <= node.start && end >= node.end) return node.max;
        return Math.max(maxRange(node.left, start, end), maxRange(node.right, start, end));
    }

    public void update(int i, int val) {
        update(root, i, val);
    }

    private void update(Tree node, int pos, int val) {
        if (node == null || pos < node.start || pos > node.end) return;
        if (node.start == node.end) {
            node.sum = node.min = node.max = val;
        } else {
            update(node.left, pos, val);
            update(node.right, pos, val);
            node.sum = node.left.sum + node.right.sum;
            node.min = Math.min(node.left.min, node.right.min);
            node.max = Math.max(node.left.max, node.right.max);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        SegmentTreeTest_Min segmentTree = new SegmentTreeTest_Min(a);
        
        while (q-- > 0) {
            int op = sc.nextInt();
            int a1 = sc.nextInt();
            int a2 = sc.nextInt();
            if (op == 1) {
                System.out.println(segmentTree.sumRange(a1, a2));
            } else if (op == 2) {
                segmentTree.update(a1, a2);
            } else if (op == 3) {
                System.out.println(segmentTree.maxRange(a1, a2));
            } else if (op == 4) {
                System.out.println(segmentTree.minRange(a1, a2));
            }
        }
        sc.close();
    }
}