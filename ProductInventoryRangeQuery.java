import java.util.Arrays;
public class ProductInventoryRangeQuery {
    static int[] productInventoryrangeQuery(int[] stocks, int target){
        return new int[] {lowerBound(stocks, target), upperBound(stocks, target)};
    }
    static int lowerBound(int[] stocks, int target){
        int left = 0, right = stocks.length - 1, res = -1;
        while (left <= right){
            int mid = left + (right - left) / 2;
            if (stocks[mid] == target){
                res = mid;
                right = mid - 1;    
            } 
            else if (stocks[mid] < target) left = mid + 1;
            else right = mid - 1;  
        }
        return res;
    }
    static int upperBound(int[] stocks, int target){
        int left = 0, right = stocks.length - 1, res = -1;
        while (left <= right){
            int mid = left + (right - left) / 2;
            if (stocks[mid] == target){
                res = mid;
                left = mid + 1;    
            } 
            else if (stocks[mid] < target) left = mid + 1;
            else right = mid - 1;  
        }
        return res;
    }
    public static void main(String[] args){
        int[] stocks = {1, 2, 3, 3, 6, 6, 7, 5, 9};
        int target1 = 3, target2 = 6, target3 = 10;
        System.out.println("Stocks value : " + Arrays.toString(stocks));
        int[] res1 = productInventoryrangeQuery(stocks, target1);
        System.out.println("Range for target " + target1 + Arrays.toString(res1));
        int[] res2 = productInventoryrangeQuery(stocks, target2);
        System.out.println("Range for target " + target2 + Arrays.toString(res2));
        int[] res3 = productInventoryrangeQuery(stocks, target3);
        System.out.println("Range for target " + target3 + Arrays.toString(res3));
       
    }
}
