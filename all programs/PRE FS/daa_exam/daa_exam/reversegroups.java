import java.util.*;
class reversegroups{
    static void reverseGroups(int[] students, int m, int i, int j) {
        if (m <= 0 || i >= j || m > (j - i + 1)) {
            return;
        }

        i = Math.max(0, i); 
        j = Math.min(students.length - 1, j); 

        for (int start = i; start <= j; start += m) {
            int end = Math.min(start + m - 1, j); 
            reverse(students, start, end);
        }
    }

    static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] students = new int[n];
        for (int k = 0; k < n; k++) {
            students[k] = k + 1;
        }
        
        int m = sc.nextInt();

        int i = sc.nextInt();
        int j = sc.nextInt();
        
        reverseGroups(students, m, i, j);
        System.out.println(Arrays.toString(students));
    }
}
