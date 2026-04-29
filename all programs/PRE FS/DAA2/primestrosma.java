package DAA2;
import java.util.*;

class Solution {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String max = "";
        String min = "";
        List<String> s = Strobogram(n);
        Collections.sort(s);
        List<String> ans = new ArrayList<>();
        for (String h : s) {
            if (!h.equals("") || !h.startsWith("0")) {  
                if (min.equals("")) {
                    min = h; 
                }
                max = h; 
                
                int k = Integer.parseInt(h);
                if (isPrime(k)) {
                    ans.add(h); 
                }
            }
        }
        Collections.sort(ans);
        System.out.println(ans);
        System.out.print(min+" "+max);
    }
    static char[][] digitPair = { { '1', '1' }, { '8', '8' }, { '6', '9' }, { '9', '6' } };
    public static List<String> Strobogram(int n) {
        return helper(n, n);
    }
    public static List<String> helper(int n, int k) {
        if (n == 0) return new ArrayList<>(Arrays.asList(""));
        if (n == 1) return new ArrayList<>(Arrays.asList("0", "1", "8"));
        
        List<String> sublist = helper(n - 2, k);
        List<String> result = new ArrayList<>();
        
        for (String str : sublist) {
            if (n != k) {
                result.add("0" + str + "0");
            }
            for (char[] pair : digitPair) {
                result.add(pair[0] + str + pair[1]);
            }
        }
        return result;
    }
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}


