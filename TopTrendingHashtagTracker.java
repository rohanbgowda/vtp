import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class TopTrendingHashtagTracker {
    static List<String> topHashtags(Map<String, Integer> freq, int k) {
        PriorityQueue<Map.Entry<String, Integer>> pq = new PriorityQueue<>((a, b) -> a.getValue() != b.getValue()
                ? Integer.compare(b.getValue(), a.getValue())
                : a.getKey().compareTo(b.getKey()));
        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            pq.offer(e);
            if (pq.size() > k) pq.poll();
        }
        List<String> result = new ArrayList<>();
        while (!pq.isEmpty()) {
            result.add(pq.poll().getKey());
        }
        Collections.reverse(result);
        return result;
    }
    public static void main(String[] args){
        Map<String, Integer> freq = new HashMap<>();
        freq.put("#java", 10);
        freq.put("#python", 15);
        freq.put("#javascript", 5);
        freq.put("#csharp", 8);
        freq.put("#ruby", 12);
        int k = 3;
        List<String> topKHashtags = topHashtags(freq, k);
        System.out.println("Top " + k + " trending hashtags: " + topKHashtags);
        System.out.println("Expected: [#python, #ruby, #java]");
    }
}
