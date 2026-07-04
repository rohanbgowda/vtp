public class SearchRotatedArray {
    static int binarySearch(int[] code, int target){
        int left = 0, right = code.length - 1;
        while (left <= right){
            int mid = left + (right - left) / 2;
            if (code[mid] == target){ 
                return mid;
            }
            if (code[left] <= code[mid]){
                if (code[left] <= target && target < code[mid]){
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            else {
                if (code[mid] < target){
                    left = mid + 1;
                } else {
                    right = mid - 1;    
                }
            }
        }
        return -1;
    } 
    public static void main(String[] args) {
        int[] code = {11, 12, 13, 14, 7, 8, 9};
        int target = 8;
        int res = binarySearch(code, target);
        System.out.println("Target product code is at " + target + " is found : " + res);

    }
}
