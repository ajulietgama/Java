import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;


public class TransactionAnalyzer {

    public static Object[] analyzeTransactions(int[] transactions) {
        int sumTotal = 0;
        int maxTransaction = Integer.MIN_VALUE;
        long countAboveThousand = 0L;
        List<Integer> uniqueTransactions;

        for (int transaction : transactions) {
            sumTotal += transaction;
            maxTransaction = Math.max(maxTransaction, transaction);

            if (transaction > 1000) {
                countAboveThousand++;

            }
        }

        Arrays.sort(transactions);

        uniqueTransactions = new ArrayList<>();

        for (int i = 0; i < transactions.length; i++) {
            if (i == 0 || transactions[i] != transactions[i-1]) {
                uniqueTransactions.add(transactions[i]);
            }
        }

        return new Object[]{sumTotal, maxTransaction, countAboveThousand, uniqueTransactions};


    }
}
