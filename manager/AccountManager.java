package manager;

import exceptions.InvalidAccountException;
import models.Account;
import models.CheckingAccount;
import models.SavingsAccount;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * AccountManager — manages all bank accounts.
 * Demonstrates encapsulation of business logic separate from data models.
 */
public class AccountManager {

    private final Map<String, Account> accounts = new HashMap<>();
    private final Random random = new Random();

    // ──────────────────────────────────────────────
    // Account creation
    // ──────────────────────────────────────────────

    public SavingsAccount createSavingsAccount(String ownerName, double initialDeposit) {
        String number = generateAccountNumber("SAV");
        SavingsAccount account = new SavingsAccount(number, ownerName, initialDeposit);
        accounts.put(number, account);
        return account;
    }

    public CheckingAccount createCheckingAccount(String ownerName, double initialDeposit,
                                                  double overdraftLimit) {
        String number = generateAccountNumber("CHK");
        CheckingAccount account = new CheckingAccount(number, ownerName, initialDeposit, overdraftLimit);
        accounts.put(number, account);
        return account;
    }

    // ──────────────────────────────────────────────
    // Lookup
    // ──────────────────────────────────────────────

    public Account findAccount(String accountNumber) throws InvalidAccountException {
        Account account = accounts.get(accountNumber.toUpperCase());
        if (account == null) {
            throw new InvalidAccountException("No account found with number: " + accountNumber);
        }
        return account;
    }

    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }

    public boolean hasAccounts() {
        return !accounts.isEmpty();
    }

    // ──────────────────────────────────────────────
    // Utility
    // ──────────────────────────────────────────────

    private String generateAccountNumber(String prefix) {
        return prefix + "-" + (100000 + random.nextInt(900000));
    }
}
