package models;

import exceptions.InsufficientFundsException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Abstract base class representing a bank account.
 * Demonstrates: Abstraction, Encapsulation, and Inheritance (OOP pillars).
 */
public abstract class Account {

    // Encapsulated fields — private with controlled access via getters/setters
    private final String accountNumber;
    private final String ownerName;
    private double balance;
    private final List<String> transactionHistory;

    private static final DateTimeFormatter FORMATTER =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Constructor
    public Account(String accountNumber, String ownerName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();
        logTransaction("Account opened with initial deposit of $" + String.format("%.2f", initialDeposit));
    }

    // ──────────────────────────────────────────────
    // Abstract method — must be implemented by subclasses
    // ──────────────────────────────────────────────
    public abstract String getAccountType();
    public abstract double calculateInterest();

    // ──────────────────────────────────────────────
    // Core operations (shared by all account types)
    // ──────────────────────────────────────────────

    public void deposit(double amount) throws IllegalArgumentException {
        validatePositiveAmount(amount);
        this.balance += amount;
        logTransaction(String.format("Deposit:    +$%.2f  |  Balance: $%.2f", amount, balance));
    }

    public void withdraw(double amount) throws IllegalArgumentException, InsufficientFundsException {
        validatePositiveAmount(amount);
        if (amount > balance) {
            throw new InsufficientFundsException(amount, balance);
        }
        this.balance -= amount;
        logTransaction(String.format("Withdrawal: -$%.2f  |  Balance: $%.2f", amount, balance));
    }

    public void applyInterest() {
        double interest = calculateInterest();
        this.balance += interest;
        logTransaction(String.format("Interest applied: +$%.2f  |  Balance: $%.2f", interest, balance));
    }

    // ──────────────────────────────────────────────
    // Validation helper (input validation)
    // ──────────────────────────────────────────────
    protected void validatePositiveAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero. Received: " + amount);
        }
    }

    // ──────────────────────────────────────────────
    // Transaction logging
    // ──────────────────────────────────────────────
    private void logTransaction(String detail) {
        String entry = "[" + LocalDateTime.now().format(FORMATTER) + "]  " + detail;
        transactionHistory.add(entry);
    }

    public void printTransactionHistory() {
        System.out.println("\n  ── Transaction History for Account " + accountNumber + " ──");
        if (transactionHistory.isEmpty()) {
            System.out.println("  No transactions yet.");
        } else {
            transactionHistory.forEach(t -> System.out.println("  " + t));
        }
        System.out.println();
    }

    // ──────────────────────────────────────────────
    // Getters (Encapsulation — controlled read access)
    // ──────────────────────────────────────────────
    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName()     { return ownerName; }
    public double getBalance()       { return balance; }
    public List<String> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    // ──────────────────────────────────────────────
    // Display summary
    // ──────────────────────────────────────────────
    public void printSummary() {
        System.out.println("  ┌─────────────────────────────────────────┐");
        System.out.printf ("  │  %-41s│%n", getAccountType() + " Account");
        System.out.printf ("  │  Account #:  %-28s│%n", accountNumber);
        System.out.printf ("  │  Owner:      %-28s│%n", ownerName);
        System.out.printf ("  │  Balance:    $%-27.2f│%n", balance);
        System.out.printf ("  │  Interest:   $%-27.2f│%n", calculateInterest());
        System.out.println("  └─────────────────────────────────────────┘");
    }
}
