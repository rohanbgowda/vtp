public class MaximumSubArrayProfit {
    public static int maximumSubArrayProfit(int[] arr){
        if (arr == null || arr.length == 0) return 0;
        int maxSum = arr[0], curr = arr[0];
        for (int i = 1; i < arr.length; i++){
            curr = Math.max(arr[i], curr + arr[i]);
            maxSum = Math.max(maxSum, curr);
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int[] market1 = {4, -1, 2, 1};
        System.out.println("Market 1 Profit:" + maximumSubArrayProfit(market1));
        int[] market2 = {-4, -1, -2, -1};
        System.out.println("Market 2 Profit:" + maximumSubArrayProfit(market2));
        
    }
}
