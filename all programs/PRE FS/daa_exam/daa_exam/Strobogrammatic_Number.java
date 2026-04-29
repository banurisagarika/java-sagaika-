import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Strobogrammatic_Number {
    public static void main(String[] args) {
        Strobogrammatic_Number out = new Strobogrammatic_Number();
        Solution s = out.new Solution();
        System.out.println(s.findStrobogrammatic(3));
    }

    class Solution {
        // not char[], because List can direct return as result
        List<String> singleDigitList = new ArrayList<>(Arrays.asList("0", "1", "8"));
        // except '0', a special case
        char[][] digitPair = { { '1', '1' }, { '8', '8' }, { '6', '9' }, { '9', '6' } };

        public List<String> findStrobogrammatic(int n) {
            return dfs(n, n);
        }

        public List<String> dfs(int k, int n) {
            if (k <= 0) {
                return new ArrayList<String>(Arrays.asList(""));
            }
            if (k == 1) {
                return singleDigitList;
            }
            List<String> subList = dfs(k - 2, n);
            List<String> result = new ArrayList<>();
            for (String str : subList) {
                if (k != n) { // @note: cannot start with 0
                    result.add("0" + str + "0");
                }
                for (char[] aDigitPair : digitPair) {
                    result.add(aDigitPair[0] + str + aDigitPair[1]);
                }
            }
            return result;
        }
    }
}