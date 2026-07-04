public class WaterContainerOptimization {
    static int maxWater(int[] heights){
        int left = 0, right = heights.length -1;
        int max = 0;
        while (left < right){
            max = Math.max(max, Math.min(heights[left], heights[right]) * (right - left));
            if (heights[left] < heights[right]){
                left++;
            } else {
                right--;
            }
        }
        return max;
    }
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

    public static void main(String[] args) {
        int[] heights = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("Maximum water that can be contained is: " + maxWater(heights));
        int maxArea = maxWater(heights);
        System.out.println("Maximum water stored: " + maxArea);
    }
}
