import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
public class NextGreaterPrice {
    static int[] nextGreaterPrice(int[] prices){
        int n = prices.length;
        int[] res = new int[n];
        Arrays.fill(res, -1);
        Deque<Integer> stack = new ArrayDeque<>();
    for (int i = 0; i < n; i++){
        while (!stack.isEmpty() && prices[stack.peek()] < prices[i]){
            res[stack.pop()] = prices[i];
        } 
        stack.push(i);
            
        }
        return res;
    }   

    public static void main(String[] args){
        testRun(new int[]{100, 80, 120, 130, 70, 60, 100, 125});
        testRun(new int[]{100, 90, 80, 70, 60});
        testRun(new int[]{-1, -1, -1, -1, -1});
        testRun(new int[]{1, 2, 3, 4, 5});
        testRun(new int[]{5, 4, 3, 2, 1});
        testRun(new int[]{98});
    }
    private static void testRun(int[] values){
        int[] result = nextGreaterPrice(values);
        System.out.println("prices: " + Arrays.toString(values));
        System.out.println("alerts: " + Arrays.toString(result));
    }
}