import java.util.*;

class medianoftwosortedarrays {
    public double findMedianSortedArrays(int[] arr1, int[] arr2) {
        int x = arr1.length;
        int y = arr2.length;
        // If arr1 has more elements, then call findMedianSortedArrays with reversed
        // parameters
        if (x > y)
            findMedianSortedArrays(arr2, arr1);
        int low = 0;
        int high = x;
        while (low <= high) {
            int midX = (low + high) / 2;
            int midY = (x + y + 1) / 2 - midX;

            // If midX = 0, it means nothing is there on left side. Use -INF for max
            // Edge cases:
            // If midX = 0, it means nothing is there on left side. Use -INF for maxLeftX
            // If midY = length of input, it means nothing is there on right side.
            // Use +INF for minRightX
            int maxLeftX = (midX == 0) ? Integer.MIN_VALUE : arr1[midX - 1];
            int minRightX = (midX == x) ? Integer.MAX_VALUE : arr1[midX];
            int maxLeftY = (midY == 0) ? Integer.MIN_VALUE : arr2[midY - 1];
            int minRightY = (midY == y) ? Integer.MAX_VALUE : arr2[midY];

            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
                // Array partitioning is @ correct place
                // Now get max of left elements and min of right elements to get the median
                // in case of even length combined array size or
                // get max of left for odd length combined array size
                if ((x + y) % 2 == 0) {
                    return ((double) (Math.max(maxLeftX, maxLeftY) +
                            Math.min(minRightX, minRightY))) / 2;
                } else {
                    return (double) Math.max(maxLeftX, maxLeftY);
                }
            } else if (maxLeftX > minRightY)
            // We are too far on right side for midX. Need to move left
            {
                high = midX - 1;
            } else if (minRightX < maxLeftY)
            // We are too far on left side for midX. Need to move right
            {
                low = midX + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[] A = new int[m];
        int[] B = new int[n];
        for (int i = 0; i < m; i++)
            A[i] = sc.nextInt();
        for (int i = 0; i < n; i++)
            B[i] = sc.nextInt();
        System.out.println(new medianoftwosortedarrays().findMedianSortedArrays(A, B));
    }
}