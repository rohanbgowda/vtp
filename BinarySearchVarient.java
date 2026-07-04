public class BinarySearchVarient {
    static int binarySearchVarient(int[] arr, int target){
        int left = 0, right = arr.length - 1;
        while (left <= right){
            int mid = left + (right - left) / 2;
            if (arr[mid] == target){ 
                return mid;
            }
            else if (arr[mid] < target){
                 left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 3, 6, 6, 7, 5, 9};
        int target = 9;
        int index = binarySearchVarient(arr, target);
        if (index != -1){
            System.out.println("Element " + target + " found at index : " + index);
        } else {
            System.out.println("Element " + target + " not found in the array");
        }
    }
}
