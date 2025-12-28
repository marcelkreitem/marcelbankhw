/**
 * A premium bank account that functions like a standard account but has
 * no credit limit, allowing unlimited overdraft. Withdrawals are not
 * restricted by balance.
 */
public class PremiumAccount implements IAccount {
    private final int accountNumber;
    private double balance;

    /**
     * Construct a premium account with the given account number.
     *
     * @param accountNumber the unique account number
     */
    public PremiumAccount(int accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }

    @Override
    public void Deposit(double amount) {
        // Ignore non‑positive deposits
        if (amount <= 0) {
            return;
        }
        balance += amount;
    }

    @Override
    public double Withdraw(double amount) {
        // Ignore non‑positive withdrawals
        if (amount <= 0) {
            return 0.0;
        }
        // Premium accounts have no credit limit, so the full amount can be withdrawn
        balance -= amount;
        return amount;
    }

    @Override
    public double GetCurrentBalance() {
        return balance;
    }

    @Override
    public int GetAccountNumber() {
        return accountNumber;
    }
}