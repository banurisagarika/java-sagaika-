import java.util.*;

public class StringPacketSplitter {
    public static List<Integer> getPacketSizes(String s) {
        List<Integer> packetSizes = new ArrayList<>();
        Set<Character> seen = new HashSet<>();
        int count = 0;
        
        for (char c : s.toCharArray()) {
            if (seen.contains(c)) {
                packetSizes.add(count);
                count = 1;
                seen.clear();
            } else {
                count++;
            }
            seen.add(c);
        }
        if (count > 0) {
            packetSizes.add(count);
        }
        
        return packetSizes;
    }

    public static void main(String[] args) {
        String input = "abacdaefgheijklmi";
        List<Integer> packetSizes = getPacketSizes(input);
        System.out.println(packetSizes);
    }
}
