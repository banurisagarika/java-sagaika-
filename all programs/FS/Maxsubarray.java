import java.util.*;

class Maxsubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();           // Input size
        int[] arr = new int[n];         // Input array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();      // Read array elements
        }

        int k = sc.nextInt();           // Window size
        func(arr, n, k);                // Call function

        sc.close();
    }

    static void func(int[] arr, int n, int k) {
        ArrayList<Integer> ls = new ArrayList<>();
        int maximum;

        // First window
        for (int i = 0; i < k; i++) {
            ls.add(arr[i]);
        }

        maximum = Collections.max(ls);
        System.out.print(maximum + " ");

        // Remaining windows
        for (int i = k; i < n; i++) {
            ls.remove(0);              // Remove first element of window
            ls.add(arr[i]);            // Add next element to window
            maximum = Collections.max(ls);  // Find max in current window
            System.out.print(maximum + " ");
        }
    }
}
