import java.util.*;

public class kokobanana {

    public static int minEatingSpeed(int[] piles, int hrs) {
        // Initalize the left and right boundaries
        int left = 1, right = 1;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }
        while (left < right) {
            // Get the middle index between left and right boundary indexes.
            // hourSpent stands for the total hour Koko spends.
            int middle = (left + right) / 2;

            int hourSpent = 0;
            // Iterate over the piles and calculate hourSpent.
            // We increase the hourSpent by ceil(pile / middle)
            for (int pile : piles) {
                hourSpent += Math.ceil((double) pile / middle);
            }
            // Check if middle is a workable speed, and cut the search space by half.
            if (hourSpent <= hrs) {
                right = middle;
            } else {
                left = middle + 1;
            }
        }
        // Once the left and right boundaries coincide, we find the target value,
        // that is, the minimum workable eating speed.
        return right;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String[] str = sc.nextLine().split(" ");
        int[] boxes = new int[str.length];
        for (int i = 0; i < str.length; i++) {
            boxes[i] = Integer.valueOf(str[i]);
        }
        int hours = sc.nextInt();
        System.out.println(minEatingSpeed(boxes, hours));
    }
}