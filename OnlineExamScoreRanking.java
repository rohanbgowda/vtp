import java.util.Arrays;
public class OnlineExamScoreRanking {
    static void quickSort(int[] arr, int low, int high){
        if (low < high){
            int pivot = partition(arr, low, high);
            quickSort(arr, low, pivot - 1);
            quickSort(arr, pivot + 1, high);
        }
    }
    static int partition(int[] arr, int low, int high){
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++){
            if (arr[j] <= pivot){
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
    public static void main(String[] args){
        int[] scores = {85, 92, 75, 88, 95, 70, 90};
        System.out.println("Original Scores: " + Arrays.toString(scores));
        quickSort(scores, 0, scores.length - 1);
        System.out.println("Sorted Scores: " + Arrays.toString(scores));
    }
}