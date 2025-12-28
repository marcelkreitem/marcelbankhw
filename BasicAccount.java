/**
 * A basic bank account that does not allow overdraft and has a single
 * per‑transaction withdrawal limit. The account balance cannot go below
 * zero and withdrawals beyond the withdrawal limit are capped at that
 * limit.
 */
public class BasicAccount implements IAccount {
    private final int accountNumber;
    private double balance;
    private final double withdrawalLimit;

    /**
     * Construct a basic account with the given account number and withdrawal limit.
     *
     * @param accountNumber the unique account number
     * @param withdrawalLimit the maximum amount that can be withdrawn in a single transaction
     */
    public BasicAccount(int accountNumber, double withdrawalLimit) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        // ensure withdrawal limit is positive
        this.withdrawalLimit = Math.abs(withdrawalLimit);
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
        // Determine the maximum we can withdraw: cannot exceed withdrawal limit or current balance
        double maxAllowed = Math.min(withdrawalLimit, balance);
        double actualWithdraw = Math.min(amount, maxAllowed);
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
     * Get the per‑transaction withdrawal limit for this account.
     *
     * @return the withdrawal limit
     */
    public double getWithdrawalLimit() {
        return withdrawalLimit;
    }
}