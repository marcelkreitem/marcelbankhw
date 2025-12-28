import java.util.List;

public interface IBank {
    /**
     * Open a new account and add it to the bank's list of accounts.
     *
     * @param account the account to add
     */
    void OpenAccount(IAccount account);

    /**
     * Close an existing account based on its account number.
     *
     * If the account is not found, the request is ignored. If the account is found and has
     * a non‑negative balance, it is removed from the bank. If the account is found but
     * has a negative balance, a message should be printed and the account should remain.
     *
     * @param accountNumber the account number to close
     */
    void CloseAccount(int accountNumber);

    /**
     * Retrieve all accounts currently held by the bank.
     *
     * @return a list of all accounts
     */
    List<IAccount> GetAllAccounts();

    /**
     * Retrieve all accounts that are currently in debt (negative balance).
     *
     * @return a list of accounts with negative balance
     */
    List<IAccount> GetAllAccountsInDebt();

    /**
     * Retrieve all accounts with a balance greater than the supplied value.
     *
     * @param balanceAbove the threshold for the account balances
     * @return a list of accounts with balance greater than balanceAbove
     */
    List<IAccount> GetAllAccountsWithBalance(double balanceAbove);
}