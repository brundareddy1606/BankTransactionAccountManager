package bank;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class BankManager {

    private final Map<String, Account> accounts = new LinkedHashMap<>();

    public void addAccount(Account account) {

        if (account == null) {
            throw new IllegalArgumentException(
                    "Account cannot be null.");
        }

        if (accounts.containsKey(account.getAccountNumber())) {
            throw new IllegalArgumentException(
                    "Account number already exists.");
        }

        accounts.put(account.getAccountNumber(), account);
    }

    public Account findAccount(String accountNumber)
            throws AccountNotFoundException {

        Account account = accounts.get(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException(
                    "Account not found: " + accountNumber);
        }

        return account;
    }

    public synchronized void transfer(
            String fromNumber,
            String toNumber,
            BigDecimal amount) throws BankException {

        if (fromNumber.equals(toNumber)) {
            throw new BankException(
                    "Source and destination must be different.");
        }

        Account from = findAccount(fromNumber);
        Account to = findAccount(toNumber);

        Account.validateAmount(amount);

        if (from.getBalance()
                .subtract(from.getMinimumBalance())
                .compareTo(amount) < 0) {

            throw new InsufficientFundsException(
                    "Insufficient funds for this transfer.");
        }

        from.withdraw(amount);
        to.deposit(amount);

        from.recordTransfer(
                "Transfer sent to " + toNumber + ": -" + amount);

        to.recordTransfer(
                "Transfer received from " + fromNumber + ": +" + amount);
    }

    public void exportStatement(
            String accountNumber,
            Path outputFile)
            throws BankException, IOException {

        Account account = findAccount(accountNumber);

        StringBuilder statement = new StringBuilder();

        statement.append("BANK ACCOUNT STATEMENT\n");
        statement.append("======================\n");

        statement.append("Account holder: ")
                .append(account.getHolderName()).append('\n');

        statement.append("Account number: ")
                .append(account.getAccountNumber()).append('\n');

        statement.append("Account type: ")
                .append(account.getAccountType()).append('\n');

        statement.append("Current balance: INR ")
                .append(account.getBalance()).append("\n\n");

        statement.append("TRANSACTION HISTORY\n");
        statement.append("-------------------\n");

        for (String transaction : account.getTransactions()) {
            statement.append(transaction).append('\n');
        }

        Files.writeString(outputFile, statement.toString());
    }

    public Map<String, Account> getAccounts() {
        return Map.copyOf(accounts);
    }
}