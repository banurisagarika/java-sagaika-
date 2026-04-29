import java.util.*;

// A simple pair class in Java 
class Pair {
    private final int x;
    private final int y;

    Pair(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

class Quicksortiterative {
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static int partition(int a[], int start, int end) {
        // Pick the rightmost element as a pivot from the array
        int pivot = a[end];
        // elements less than the pivot will go to the left of `pIndex`
        // elements more than the pivot will go to the right of `pIndex`
        // equal elements can go either way
        int pIndex = start;
        // each time we find an element less than the pivot, `pIndex` is incremented,
        // and that element would be placed before the pivot.
        for (int i = start; i < end; i++) {
            if (a[i] < pivot) {
                swap(a, i, pIndex);
                pIndex++;
            }
        }
        // swap `pIndex` with pivot
        swap(a, pIndex, end);
        // return `pIndex` (index of the pivot element)
        return pIndex;
    }

    // Iterative Quicksort routine
    public static void iterativeQuicksort(int[] a) {
        // create a stack for storing subarray start and end index
        Stack<Pair> stack = new Stack<>();
        // get the starting and ending index of the given array
        int start = 0;
        int end = a.length - 1;
        // push the start and end index of the array into the stack
        stack.push(new Pair(start, end));
        // loop till stack is empty
        while (!stack.empty()) {
            // remove top pair from the list and get subarray starting
            // and ending indices
            start = stack.peek().getX();
            end = stack.peek().getY();
            stack.pop();
            // rearrange elements across pivot
            int pivot = partition(a, start, end);
            // push subarray indices containing elements that are
            // less than the current pivot to stack
            if (pivot - 1 > start) {
                stack.push(new Pair(start, pivot - 1));
            }
            // push subarray indices containing elements that are
            // more than the current pivot to stack
            if (pivot + 1 < end) {
                stack.push(new Pair(pivot + 1, end));
            }
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("enter the elements of array ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Original Array:" + Arrays.toString(a));
        // call quickSort routine to sort the array
        iterativeQuicksort(a);
        // print the sorted array
        System.out.println("\nSorted Array:" + Arrays.toString(a));
    }
}