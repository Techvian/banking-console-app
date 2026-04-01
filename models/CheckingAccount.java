package models;

import exceptions.InsufficientFundsException;

/**
 * CheckingAccount — extends Account (Inheritance).
 * Supports an overdraft limit and earns minimal interest.
 */
public class CheckingAccount extends Account {

    private static final double INTEREST_RATE = 0.005;  // 0.5% annual
    private final double overdraftLimit;

    public CheckingAccount(String accountNumber, String ownerName,
                            double initialDeposit, double overdraftLimit) {
        super(accountNumber, ownerName, initialDeposit);
        this.overdraftLimit = overdraftLimit;
    }

    // ──────────────────────────────────────────────
    // Override abstract methods
    // ──────────────────────────────────────────────

    @Override
    public String getAccountType() {
        return "Checking";
    }

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }

    // Override withdraw to allow overdraft up to the limit
    @Override
    public void withdraw(double amount) throws IllegalArgumentException, InsufficientFundsException {
        validatePositiveAmount(amount);
        double available = getBalance() + overdraftLimit;
        if (amount > available) {
            throw new InsufficientFundsException(amount, available);
        }
        // Directly reduce balance (can go negative within overdraft)
        double newBalance = getBalance() - amount;
        // Manually invoke parent's deposit/withdraw to keep balance correct:
        // We deposit to bring to 0 then handle overdraft offset
        if (getBalance() >= amount) {
            super.withdraw(amount);
        } else {
            // Use overdraft — deposit the overdraft portion to balance, then withdraw full amount
            double overdraftUsed = amount - getBalance();
            super.deposit(overdraftUsed);   // bring balance up
            super.withdraw(amount);          // then withdraw
        }
    }

    @Override
    public void printSummary() {
        super.printSummary();
        System.out.printf("  Overdraft limit: $%.2f%n%n", overdraftLimit);
    }

    public double getOverdraftLimit() { return overdraftLimit; }
}
