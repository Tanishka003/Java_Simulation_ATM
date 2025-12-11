package atm;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final String type;
    private final double amount;
    private final LocalDateTime time;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.time = LocalDateTime.now();
    }

    @Override
    public String toString() {
        String t = time.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        return type.equals("BALANCE_INQUIRY") ? "[" + t + "] " + type :
               "[" + t + "] " + type + ": $" + String.format("%.2f", amount);
    }
}
