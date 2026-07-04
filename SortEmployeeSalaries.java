import java.util.Arrays;

public class SortEmployeeSalaries {
    static void sortEmployeeSalaries(int[] salary){
        for (int i = 1; i < salary.length; i++){
            int key = salary[i];
            int j = i - 1;
            while (j >= 0 && salary[j] > key){
                salary[j + 1] = salary[j];
                j--;
            }
            salary[j + 1] = key;
        }
    }
    public static void main(String[] args) {
        int[] salary = {96000, 67000, 85000, 110000, 88000};
        System.out.println("Employee Salary:");
        System.out.println("Original Salary" + Arrays.toString(salary));
        sortEmployeeSalaries(salary);
        System.out.println("Sorted Salary in Ascending order" + Arrays.toString(salary));
    }
}
