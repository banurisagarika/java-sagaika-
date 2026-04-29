
/* 
Time complexity: O(NM log M) 
N = Number of strings 
M = Length of the longest string 
Space complexity: 
O(M)  
M = Length of the longest string  
*/
import java.util.*;

class longestcommonprefix {
    // A Function to find the string having the minimum length
    static int findMinLength(String arr[], int n) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i].length() < min) {
                min = arr[i].length();
            }
        }
        return min;
    }

    public static String longestCommonPrefix(String[] strs, int n) {
        if (strs == null || strs.length == 0)
            return "";
        int index = findMinLength(strs, n);
        String prefix;
        int prefixLen = -1;
        int low = 0, high = index;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (isCommon(strs, mid)) {
                low = mid + 1;
                prefixLen = mid;
            } else {
            }
            high = mid - 1;
        }
        prefix = strs[0].substring(0, prefixLen);
        return prefix.toString();
    }

    public static boolean isCommon(String[] str, int len) {
        String pre = str[0].substring(0, len);
        for (int i = 1; i < str.length; i++) {
            if (!str[i].startsWith(pre)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String args[]) {
        // hello hell her he
        // genesis general generic
        Scanner sc = new Scanner(System.in);
        String[] words = sc.nextLine().split(" ");
        System.out.println(longestCommonPrefix(words, words.length));
    }
}

// Input: S[] = {“abcdefgh”, “abcefgh”} 
// Output: “abc” 