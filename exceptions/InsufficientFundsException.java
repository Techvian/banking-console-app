package exceptions;

public class InsufficientFundsException extends Exception {
    private final double amountRequested;
    private final double currentBalance;

    public InsufficientFundsException(double amountRequested, double currentBalance) {
        super(String.format(
            "Insufficient funds. Requested: $%.2f | Available: $%.2f",
            amountRequested, currentBalance
        ));
        this.amountRequested = amountRequested;
        this.currentBalance = currentBalance;
    }

    public double getAmountRequested() { return amountRequested; }
    public double getCurrentBalance() { return currentBalance; }
}
