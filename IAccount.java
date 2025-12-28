public interface IAccount {
    /**
     * Deposit the specified amount into the account.
     * 
     * @param amount the amount to deposit
     */
    void Deposit(double amount);

    /**
     * Withdraw the requested amount from the account according to account rules.
     * 
     * @param amount the amount to withdraw
     * @return the actual amount withdrawn
     */
    double Withdraw(double amount);

    /**
     * Get the current balance of the account.
     * 
     * @return the current balance
     */
    double GetCurrentBalance();

    /**
     * Get the unique account number.
     * 
     * @return the account number
     */
    int GetAccountNumber();
}