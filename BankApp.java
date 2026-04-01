import exceptions.InsufficientFundsException;
import exceptions.InvalidAccountException;
import manager.AccountManager;
import models.Account;
import utils.InputValidator;

import java.util.Scanner;

/**
 * BankApp — Entry point for the Bank Account Management System.
 *
 * Demonstrates:
 *   ✔  OOP: Classes, Inheritance, Encapsulation, Polymorphism, Abstraction
 *   ✔  Exception Handling: Custom exceptions, try-catch-finally, specific error messages
 *   ✔  Input Validation: Type checking, range validation, empty-string guards
 */
public class BankApp {

    private static final AccountManager manager = new AccountManager();
    private static InputValidator validator;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        validator = new InputValidator(scanner);

        printBanner();

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = validator.readIntInRange("  → Choose an option: ", 1, 7);

            System.out.println();
            switch (choice) {
                case 1 -> openAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> viewAccount();
                case 5 -> viewAllAccounts();
                case 6 -> applyInterest();
                case 7 -> {
                    System.out.println("  Thank you for banking with us. Goodbye!\n");
                    running = false;
                }
            }
        }

        scanner.close();
    }

    // ──────────────────────────────────────────────
    // Menu Handlers
    // ──────────────────────────────────────────────

    private static void openAccount() {
        System.out.println("  ── Open New Account ──────────────────────");
        System.out.println("  1. Savings Account  (4% annual interest, max 3 withdrawals/cycle)");
        System.out.println("  2. Checking Account (0.5% annual interest, overdraft available)");

        int type = validator.readIntInRange("  Account type: ", 1, 2);
        String name = validator.readNonEmptyString("  Account holder name: ");
        double deposit = validator.readPositiveDouble("  Initial deposit amount ($): ");

        try {
            Account account;
            if (type == 1) {
                account = manager.createSavingsAccount(name, deposit);
            } else {
                double overdraft = validator.readPositiveDouble("  Overdraft limit ($): ");
                account = manager.createCheckingAccount(name, deposit, overdraft);
            }
            System.out.println("\n  ✔  Account created successfully!");
            account.printSummary();
        } catch (IllegalArgumentException e) {
            System.out.println("  ✘  Error creating account: " + e.getMessage());
        }
    }

    private static void deposit() {
        System.out.println("  ── Deposit Funds ─────────────────────────");
        String accountNum = validator.readNonEmptyString("  Account number: ");
        double amount = validator.readPositiveDouble("  Deposit amount ($): ");

        try {
            Account account = manager.findAccount(accountNum);
            account.deposit(amount);
            System.out.printf("  ✔  Deposited $%.2f. New balance: $%.2f%n%n", amount, account.getBalance());
        } catch (InvalidAccountException e) {
            System.out.println("  ✘  " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("  ✘  Invalid amount: " + e.getMessage());
        }
    }

    private static void withdraw() {
        System.out.println("  ── Withdraw Funds ────────────────────────");
        String accountNum = validator.readNonEmptyString("  Account number: ");
        double amount = validator.readPositiveDouble("  Withdrawal amount ($): ");

        try {
            Account account = manager.findAccount(accountNum);
            account.withdraw(amount);
            System.out.printf("  ✔  Withdrew $%.2f. New balance: $%.2f%n%n", amount, account.getBalance());
        } catch (InvalidAccountException e) {
            System.out.println("  ✘  Account not found: " + e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println("  ✘  " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("  ✘  Invalid amount: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("  ✘  Restriction: " + e.getMessage());
        }
    }

    private static void viewAccount() {
        System.out.println("  ── Account Details ───────────────────────");
        String accountNum = validator.readNonEmptyString("  Account number: ");

        try {
            Account account = manager.findAccount(accountNum);
            account.printSummary();

            if (validator.readYesNo("  Show transaction history?")) {
                account.printTransactionHistory();
            }
        } catch (InvalidAccountException e) {
            System.out.println("  ✘  " + e.getMessage());
        }
    }

    private static void viewAllAccounts() {
        System.out.println("  ── All Accounts ──────────────────────────");
        if (!manager.hasAccounts()) {
            System.out.println("  No accounts found. Open one to get started.\n");
            return;
        }
        for (Account account : manager.getAllAccounts()) {
            account.printSummary();
        }
    }

    private static void applyInterest() {
        System.out.println("  ── Apply Interest ────────────────────────");
        if (!manager.hasAccounts()) {
            System.out.println("  No accounts found.\n");
            return;
        }

        if (validator.readYesNo("  Apply interest to ALL accounts?")) {
            for (Account account : manager.getAllAccounts()) {
                double before = account.getBalance();
                account.applyInterest();
                System.out.printf("  ✔  [%s] %s | $%.2f → $%.2f%n",
                    account.getAccountNumber(), account.getOwnerName(),
                    before, account.getBalance());
            }
            System.out.println();
        }
    }

    // ──────────────────────────────────────────────
    // UI Helpers
    // ──────────────────────────────────────────────

    private static void printBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════╗");
        System.out.println("  ║     JAVA BANK MANAGEMENT SYSTEM          ║");
        System.out.println("  ║     Demonstrating Core OOP Principles    ║");
        System.out.println("  ╚══════════════════════════════════════════╝");
        System.out.println();
    }

    private static void printMainMenu() {
        System.out.println("  ──────────────────────────────────────────");
        System.out.println("  1.  Open new account");
        System.out.println("  2.  Deposit funds");
        System.out.println("  3.  Withdraw funds");
        System.out.println("  4.  View account details");
        System.out.println("  5.  View all accounts");
        System.out.println("  6.  Apply interest");
        System.out.println("  7.  Exit");
        System.out.println("  ──────────────────────────────────────────");
    }
}
