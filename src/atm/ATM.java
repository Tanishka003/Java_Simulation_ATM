package atm;

import java.util.Scanner;

public class ATM {
    private final Bank bank;
    private Account current;
    private final Scanner sc = new Scanner(System.in);

    public ATM(Bank bank) { this.bank = bank; }

    public void start() {
        System.out.println("=== BANK ATM SYSTEM ===");
        while (true) {
            System.out.println("\n1. User Login\n2. Admin Login\n3. Exit");
            int c = readInt("Choose: ");
            switch (c) {
                case 1 -> userLogin();
                case 2 -> adminLogin();
                case 3 -> { bank.save(); System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid.");
            }
        }
    }

    private void userLogin() {
        if (!login()) return;
        while (true) {
            userMenu();
            int c = readInt("Choose: ");
            try {
                switch (c) {
                    case 1 -> balance();
                    case 2 -> deposit();
                    case 3 -> withdraw();
                    case 4 -> history();
                    case 5 -> changePin();
                    case 6 -> { System.out.println("Logged out."); return; }
                    default -> System.out.println("Invalid.");
                }
            } catch (Exception e) { System.out.println(e.getMessage()); }
        }
    }

    private void adminLogin() {
        System.out.print("Admin PIN: ");
        if (!bank.adminLogin(sc.nextLine())) {
            System.out.println("Access denied.");
            return;
        }
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. View All Accounts\n2. Create Account\n3. Logout");
            int c = readInt("Choose: ");
            switch (c) {
                case 1 -> viewAll();
                case 2 -> createAccount();
                case 3 -> { System.out.println("Admin logged out."); return; }
                default -> System.out.println("Invalid.");
            }
        }
    }

    private boolean login() {
        for (int i = 0; i < 3; i++) {
            System.out.print("Account Number: ");
            String acc = sc.nextLine();
            System.out.print("PIN: ");
            String pin = sc.nextLine();
            current = bank.login(acc, pin);
            if (current != null) {
                System.out.println("Welcome, " + acc + "!");
                return true;
            }
            System.out.println("Invalid. " + (2 - i) + " attempts left.");
        }
        return false;
    }

    private void userMenu() {
        System.out.println("\n--- USER MENU ---");
        System.out.println("1. Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. History");
        System.out.println("5. Change PIN");
        System.out.println("6. Logout");
    }

    private void balance() {
        System.out.println("Balance: $" + current.getBalance());
        current.getHistory().add(new Transaction("BALANCE_INQUIRY", 0));
    }

    private void deposit() {
        double amt = readDouble("Amount: ");
        current.deposit(amt);
        System.out.println("$" + amt + " deposited.");
    }

    private void withdraw() throws Exception {
        double amt = readDouble("Amount: ");
        current.withdraw(amt);
        System.out.println("$" + amt + " withdrawn.");
    }

    private void history() {
        System.out.println("--- HISTORY ---");
        if (current.getHistory().isEmpty()) System.out.println("None");
        else current.getHistory().forEach(System.out::println);
    }

    private void changePin() {
        System.out.print("New PIN: ");
        String p1 = sc.nextLine();
        System.out.print("Confirm: ");
        if (p1.equals(sc.nextLine())) {
            current.setPin(p1);
            System.out.println("PIN changed!");
        } else System.out.println("Mismatch.");
    }

    private void viewAll() {
        System.out.println("--- ALL ACCOUNTS ---");
        for (Account a : bank.getAllAccounts()) {
            System.out.println(a.getAccountNumber() + " | Balance: $" + a.getBalance());
        }
    }

    private void createAccount() {
        System.out.print("New Account Number: ");
        String acc = sc.nextLine();
        System.out.print("Initial PIN: ");
        String pin = sc.nextLine();
        double bal = readDouble("Initial Balance: ");
        try {
            bank.createAccount(acc, pin, bal);
            System.out.println("Account created!");
        } catch (Exception e) { System.out.println(e.getMessage()); }
    }

    private int readInt(String p) {
        while (true) { System.out.print(p); try { return Integer.parseInt(sc.nextLine()); } catch (Exception e) { System.out.println("Invalid."); } }
    }

    private double readDouble(String p) {
        while (true) { System.out.print(p); try { double v = Double.parseDouble(sc.nextLine()); if (v >= 0) return v; System.out.println(">= 0"); } catch (Exception e) { System.out.println("Invalid."); } }
    }
}
