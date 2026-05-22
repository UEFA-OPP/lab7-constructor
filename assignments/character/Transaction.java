import java.time.Instant;
import java.util.UUID;

public class Transaction {
    private final String transactionId;
    private final double amount;
    private final Instant timestamp;

    public Transaction(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Dugnelt sur ese bish");
        }
        this.transactionId = UUID.randomUUID().toString();
        this.amount = amount;
        this.timestamp = Instant.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}