package atm;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Account {
    private final String accountNumber;
    private String pin;
    private double balance;
    private final List<Transaction> history = new ArrayList<>();

    public Account(String accountNumber, String pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public boolean validatePin(String pin) { return this.pin.equals(pin); }
    public void setPin(String newPin) { this.pin = newPin; }
    public double getBalance() { return balance; }
    public List<Transaction> getHistory() { return history; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            history.add(new Transaction("DEPOSIT", amount));
        }
    }

    public void withdraw(double amount) throws Exception {
        if (amount <= 0) throw new Exception("Amount must be positive");
        if (balance < amount) throw new Exception("Insufficient funds");
        balance -= amount;
        history.add(new Transaction("WITHDRAWAL", amount));
    }

    public void save(PrintWriter out) {
        out.println(accountNumber + "," + pin + "," + balance);
        for (Transaction t : history) out.println("  " + t);
    }

    public static Account load(Scanner in) {
        String[] p = in.nextLine().split(",");
        Account a = new Account(p[0], p[1], Double.parseDouble(p[2]));
        while (in.hasNextLine()) {
            String line = in.nextLine().trim();
            if (line.isEmpty() || !line.startsWith("[")) break;
            String type = line.split(" ")[1].replace("]", "");
            double amt = type.equals("BALANCE_INQUIRY") ? 0 : Double.parseDouble(line.split("\\$")[1]);
            a.history.add(new Transaction(type, amt));
        }
        return a;
    }
}
