import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;
public class FraudlantTransactionDetection {
    static List<Integer> fraudlantTransaction(int[] transactions){
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        for (int transaction : transactions) {
            if (!seen.add(transaction)) duplicates.add(transaction);
        }
        return new ArrayList<>(duplicates);
    }


    public static void main(String[] args) {
        int[] transactions = {1000, 1200, 1400, 1020, 1200, 1500};
        System.out.println("Analysing transactions :");
        List<Integer> fraud_transaction = fraudlantTransaction(transactions);
        System.out.println("Flagged Transaction : " + fraud_transaction);

    }
}
