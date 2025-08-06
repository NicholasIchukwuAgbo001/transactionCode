import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransactionListTest {

    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();

        LocalDate today = LocalDate.now();
        LocalDate fiveDaysAgo = today.minusDays(5);
        LocalDate threeDaysAgo = today.minusDays(3);
        LocalDate twoDaysAgo = today.minusDays(2);
        LocalDate oneDayAgo = today.minusDays(1);

        transactions.add(new Transaction("Bukku", "Niko", 1000.0, fiveDaysAgo));
        transactions.add(new Transaction("Niko", "Bukku", 2100.0, threeDaysAgo));
        transactions.add(new Transaction("Mike", "John", 5300.0, twoDaysAgo));
        transactions.add(new Transaction("John", "Mike", 6800.0, oneDayAgo));

        LocalDate startDate = threeDaysAgo;
        LocalDate endDate = today;

        List<Transaction> result = TransactionList.getTransactionsBetween(transactions, startDate, endDate);

        System.out.println("\nFiltered Transactions from " + startDate + " to " + endDate + ":\n");
        if (result.isEmpty()) {
            System.out.println("No transactions found in the given date range.");
        } else {
            result.forEach(System.out::println);
        }
    }
}
