import java.util.List;
import java.util.ArrayList;
public class GenerateAllSubsets {
    static List<List<Integer>> subsets(int[] arr){
        List<List<Integer>> res = new ArrayList<>();
        subsetHelper(arr, 0, new ArrayList<>(), res);
        return res;
    }
    static void subsetHelper(int[] arr,int start, List<Integer> curr, List<List<Integer>> res){
        res.add(new ArrayList<>());
        for (int i = start; i < arr.length; i++){
            curr.add(arr[i]);
            subsetHelper(arr, i + 1, curr, res);
            curr.remove(curr.size() - 1);
        }
    }
    public static void main(String[] args) {
        int[] products = {10, 20, 30};
        System.out.println("Generating all subsets of products:");
        List<List<Integer>> all_bundle = subsets(products);
        System.out.println("Total Combinations generated:");
        for (List<Integer> bundle : all_bundle){
            if (bundle.isEmpty()){
                System.out.println("[] Empty bundles");
            } else {
                System.out.println(bundle);
            }
        }
    }
}
  