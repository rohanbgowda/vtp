import java.util.Arrays;
public class MinimumCapacityShip {
    static int shipsWithMinCapacity(int[] packages, int days){
        int low = Arrays.stream(packages).max().getAsInt();
        int high = Arrays.stream(packages).sum();
        while (low < high){
            int mid = low + (high - low) / 2;
            int days_needed = 1, current_load = 0;
            for (int weight : packages){
                if (current_load + weight > mid){
                    days_needed++;
                    current_load = 0;
                }
                current_load += weight;
            }
            if (days_needed > days){
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
    public static void main(String[] args){
        int[] packages_weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int days1 = 3;
        System.out.println("Weights:" + Arrays.toString(packages_weights));
        System.out.println("Target days:" + days1);
        System.out.println("Minimum capacity required:" + shipsWithMinCapacity(packages_weights, days1));
    }
}
