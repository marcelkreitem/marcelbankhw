import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A simple bank implementation that manages a collection of accounts.
 */
public class Bank implements IBank {
    private final List<IAccount> accounts;

    /**
     * Create a new bank with no accounts.
     */
    public Bank() {
        this.accounts = new ArrayList<>();
    }

    @Override
    public void OpenAccount(IAccount account) {
        // Add the account only if it is not null and not already present by account number
        if (account == null) {
            return;
        }
        // Ensure no duplicate account numbers
        for (IAccount acc : accounts) {
            if (acc.GetAccountNumber() == account.GetAccountNumber()) {
                return;
            }
        }
        accounts.add(account);
    }

    @Override
    public void CloseAccount(int accountNumber) {
        // Find the account by number
        IAccount toRemove = null;
        for (IAccount acc : accounts) {
            if (acc.GetAccountNumber() == accountNumber) {
                toRemove = acc;
                break;
            }
        }
        if (toRemove == null) {
            // Account not found; ignore request
            return;
        }
        // Remove only if balance is non‑negative
        if (toRemove.GetCurrentBalance() >= 0) {
            accounts.remove(toRemove);
        } else {
            System.out.println("Account not closed due to debt");
        }
    }

    @Override
    public List<IAccount> GetAllAccounts() {
        // Return an unmodifiable view to prevent external modification
        return Collections.unmodifiableList(new ArrayList<>(accounts));
    }

    @Override
    public List<IAccount> GetAllAccountsInDebt() {
        List<IAccount> inDebt = new ArrayList<>();
        for (IAccount acc : accounts) {
            if (acc.GetCurrentBalance() < 0) {
                inDebt.add(acc);
            }
        }
        return inDebt;
    }

    @Override
    public List<IAccount> GetAllAccountsWithBalance(double balanceAbove) {
        List<IAccount> filtered = new ArrayList<>();
        for (IAccount acc : accounts) {
            if (acc.GetCurrentBalance() > balanceAbove) {
                filtered.add(acc);
            }
        }
        return filtered;
    }
}