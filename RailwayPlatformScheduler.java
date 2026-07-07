import java.util.Arrays;

public class RailwayPlatformScheduler {
    static int minPlatform(int[] arrival, int[] departure) {
        Arrays.sort(arrival);
        Arrays.sort(departure);
        int minPlatform = 1;
        int maxPlatform = 1;
        int i = 1, j = 0;
        while (i < arrival.length && j < departure.length) {
            if (arrival[i] <= departure[j]) {
                minPlatform++;
                i++;
            } else {
                minPlatform--;
                j++;
            }
            maxPlatform = Math.max(maxPlatform, minPlatform);
        }
        return maxPlatform;
    }

    public static void main(String[] args) {
        int[] arrival = { 900, 940, 950, 1100, 1500, 1800 };
        int[] departure = { 910, 1200, 1120, 1130, 1900, 2000 };
        int minPlatform = minPlatform(arrival, departure);
        System.out.println("Minimum Platform required: " + minPlatform);
    }
}
