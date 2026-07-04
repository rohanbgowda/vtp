public class MissingNumber {
    public static int missingNumber(int [] attendence, int n){
        long expectedSum = (long) n * (n+1)/2;
        long actual_sum = 0;
        for (int x: attendence) actual_sum += x;
        return (int) (expectedSum -= actual_sum);
    }
    public static void main(String[] args){
        int totalStudents = 10;
        int[] presentStudent = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int missingStudent = missingNumber(presentStudent, totalStudents);
        System.out.println("Missing Students:" + missingStudent);
    }
}
