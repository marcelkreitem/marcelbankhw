/**
 * A standard bank account that supports deposits and withdrawals up to a
 * configurable credit limit (overdraft). The credit limit must be
 * negative. If a positive limit is provided, it is treated as zero.
 */
public class StandardAccount implements IAccount {
    private final int accountNumber;
    private double balance;
    private final double creditLimit;

    /**
     * Construct a standard account with the given account number and credit limit.
     *
     * @param accountNumber the unique account number
     * @param creditLimit a negative value representing the overdraft limit; if positive, it is treated as zero
     */
    public StandardAccount(int accountNumber, double creditLimit) {
        this.accountNumber = accountNumber;
        // ensure credit limit is non‑positive
        this.creditLimit = creditLimit < 0 ? creditLimit : 0.0;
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
        // Maximum amount we can withdraw given the credit limit
        double availableToWithdraw = balance - creditLimit;
        // Determine the actual withdrawal amount
        double actualWithdraw = Math.min(amount, availableToWithdraw);
        // Update balance
        balance -= actualWithdraw;
        return actualWithdraw;
    }

    @Override
    public double GetCurrentBalance() {
        return balance;
    }

    @Override
    public int GetAccountNumber() {
        return accountNumber;
    }

    /**
     * Get the credit limit for this account.
     *
     * @return the credit limit
     */
    public double getCreditLimit() {
        return creditLimit;
    }
}