import java.util.Arrays;
public class CountInversion {
    static long countInversions(int[] arr, int left, int right){
        if (left >= right){
            return 0;
        }
        int mid = (left + right) / 2;
        long inversion = countInversions(arr, left, mid) + countInversions(arr, mid + 1, right);
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right){
            if (arr[i] <= arr[j]){
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                inversion += (mid - i + 1);
            }
        }
        while (i <= mid){
            temp[k++] = arr[i++];
        }
        while (j <= right){
            temp[k++] = arr[j++];
        }
        for (int x =0; x < temp.length; x++) {
            arr[left + x] = temp[x];
        }
        return inversion;
    }
    public static void main(String[] args){
        int[] arr = {2, 4, 1, 3, 5};
        System.out.println("Original Ranking: " + Arrays.toString(arr));
        long inversions = countInversions(arr, 0, arr.length - 1);
        System.out.println("Sorted Ranking: " + Arrays.toString(arr));
        System.out.println("Total incorrect ranking pairs : " + inversions);
    }
}
