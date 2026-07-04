import java.util.Arrays;
public class PeakElement {
    static int peakElement(int[] arr){
        int left = 0, right = arr.length - 1;
        while(left < right){
            int mid = left + (right -left) / 2;
            if (arr[mid] > arr[mid + 1]) right = mid;  
            else left = mid + 1;
        }
        return left;
    }
    public static void main(String[] args){
        int[] arr1 = {1, 2, 3, 1};
        int[] arr2 = {1, 2, 1, 3, 5, 6, 4};
        int[] arr3 = {11, 22, 33, 44, 55};
        int peek_element1 = peakElement(arr1);
        System.out.println("Peak Element in " + Arrays.toString(arr1) + ": " + peek_element1);
        int peek_element2 = peakElement(arr2);
        System.out.println("Peak Element in " + Arrays.toString(arr2) + ": " + peek_element2);
        int peek_element3 = peakElement(arr3);
        System.out.println("Peak Element in " + Arrays.toString(arr3) + ": " + peek_element3);

    }
}
