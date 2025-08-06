import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class TransactionList {

    public static List<Transaction> getTransactionsBetween(
            List<Transaction> transactions, LocalDate startDate, LocalDate endDate) {

        Objects.requireNonNull(transactions, "Transactions list cannot be null");
        Objects.requireNonNull(startDate, "Start date cannot be null");
        Objects.requireNonNull(endDate, "End date cannot be null");

        return transactions.stream()
                .filter(tx -> {
                    LocalDate txDate = tx.getDate();
                    return (txDate.isEqual(startDate) || txDate.isAfter(startDate))
                            && (txDate.isEqual(endDate) || txDate.isBefore(endDate));
                })
                .collect(Collectors.toList());
    }
}