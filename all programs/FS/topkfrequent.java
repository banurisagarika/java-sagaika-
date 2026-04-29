import java.util.*;
public class topkfrequent{
    public static List<Integer> topKFrequent(int[] nums, int k){
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> map.get(a).equals(map.get(b)) ? b - a : map.get(b) - map.get(a));
        pq.addAll(map.keySet());
        List<Integer> result = new ArrayList<>();
        while (k-- > 0){
            result.add(pq.poll());
        }
        return result;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        System.out.println(topKFrequent(nums, k));
    }
}