package atm;

import java.io.*;
import java.util.*;

public class Bank {
    private final Map<String, Account> accounts = new HashMap<>();
    private static final String FILE = "accounts.txt";
    private static final String ADMIN_PIN = "9999";

    public Bank() { load(); }

    public Account login(String acc, String pin) {
        Account a = accounts.get(acc);
        return (a != null && a.validatePin(pin)) ? a : null;
    }

    public boolean adminLogin(String pin) { return ADMIN_PIN.equals(pin); }

    public void createAccount(String acc, String pin, double bal) {
        if (accounts.containsKey(acc)) throw new IllegalArgumentException("Account exists");
        accounts.put(acc, new Account(acc, pin, bal));
    }

    public Collection<Account> getAllAccounts() { return accounts.values(); }

    public void save() {
        try (PrintWriter out = new PrintWriter(FILE)) {
            for (Account a : accounts.values()) a.save(out);
        } catch (Exception e) { System.out.println("Save failed."); }
    }

    private void load() {
        File f = new File(FILE);
        if (!f.exists()) {
            accounts.put("1234567890", new Account("1234567890", "4321", 1000.00));
            accounts.put("0987654321", new Account("0987654321", "1111", 500.00));
            save();
            return;
        }
        try (Scanner in = new Scanner(f)) {
            while (in.hasNextLine()) {
                if (in.hasNext()) {
                    Account a = Account.load(in);
                    accounts.put(a.getAccountNumber(), a);
                }
            }
        } catch (Exception e) { System.out.println("Load failed. Using defaults."); }
    }
}
