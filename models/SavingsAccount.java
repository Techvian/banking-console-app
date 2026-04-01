package models;

import exceptions.InsufficientFundsException;

/**
 * SavingsAccount — extends Account (Inheritance).
 * Has an interest rate and limits on withdrawals per cycle.
 */
public class SavingsAccount extends Account {

    private static final double INTEREST_RATE = 0.04;   // 4% annual
    private static final int    MAX_WITHDRAWALS = 3;

    private int withdrawalCount;

    public SavingsAccount(String accountNumber, String ownerName, double initialDeposit) {
        super(accountNumber, ownerName, initialDeposit);
        this.withdrawalCount = 0;
    }

    // ──────────────────────────────────────────────
    // Override abstract methods (Polymorphism)
    // ──────────────────────────────────────────────

    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }

    // Override withdraw to enforce withdrawal limit
    @Override
    public void withdraw(double amount) throws IllegalArgumentException, InsufficientFundsException {
        if (withdrawalCount >= MAX_WITHDRAWALS) {
            throw new IllegalStateException(
                "Withdrawal limit reached. Savings accounts allow max " + MAX_WITHDRAWALS + " withdrawals per cycle."
            );
        }
        super.withdraw(amount);
        withdrawalCount++;
    }

    public void resetWithdrawalCount() {
        this.withdrawalCount = 0;
    }

    public int getWithdrawalsRemaining() {
        return MAX_WITHDRAWALS - withdrawalCount;
    }

    @Override
    public void printSummary() {
        super.printSummary();
        System.out.printf("  Withdrawals remaining this cycle: %d / %d%n%n",
            getWithdrawalsRemaining(), MAX_WITHDRAWALS);
    }
}
