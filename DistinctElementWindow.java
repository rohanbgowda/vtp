import java.util.Map;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
public class DistinctElementWindow {
    static List<Integer> distinctElementWindow(int[] IDs, int k){
        Map<Integer, Integer> freq = new HashMap<>();
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < IDs.length; i++){
            freq.merge(IDs[i], 1, Integer::sum);
            if (i >= k){
                freq.merge(IDs[i - k], -1, Integer::sum);
                if (freq.get(IDs[i - k]) == 0){
                    freq.remove(IDs[i - k]);

                }
            }
            if (i >= k - 1){
                res.add(freq.size());
            }
        }
        return res;
    }
    public static void main(String[] args){
        int[] IDs = {1, 2, 1, 3, 4, 2, 3};
        int k = 4;
        System.out.println("User IDs:" + Arrays.toString(IDs));
        System.out.println("Windows Size k:" + k);
        List<Integer> distinct = distinctElementWindow(IDs, k);
        System.out.println("Distinct Users:" + distinct);
    }
}
