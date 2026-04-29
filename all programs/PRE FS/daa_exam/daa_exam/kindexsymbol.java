import java.util.*;

class kindexsymbol {
    static int findKthSymbol(int n, int k) {
        if (n == 1) {
            return 0;
        }

        int mid = (int) Math.pow(2, n - 1) / 2;

        if (k <= mid) {
            return findKthSymbol(n - 1, k);
        } 
        else {
            return 1 - findKthSymbol(n - 1, k - mid);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int k = sc.nextInt();
        int result = findKthSymbol(n, k);
        System.out.println(result);
    }
}
