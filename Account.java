package bank;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Account {

    private final String accountNumber;
    private final String holderName;
    private BigDecimal balance;
    private final List<String> transactions = new ArrayList<>();

    protected Account(String accountNumber, String holderName,
            BigDecimal openingBalance) {

        if (accountNumber == null || accountNumber.isBlank())
            throw new IllegalArgumentException("Account number cannot be empty.");

        if (holderName == null || holderName.isBlank())
            throw new IllegalArgumentException("Account holder name cannot be empty.");

        if (openingBalance == null || openingBalance.scale() > 2
                || openingBalance.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Invalid opening balance.");

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance.setScale(2, RoundingMode.UNNECESSARY);

        record("Account opened. Balance: " + money(this.balance));
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public synchronized BigDecimal getBalance() {
        return balance;
    }

    public List<String> getTransactions() {
        return Collections.unmodifiableList(new ArrayList<>(transactions));
    }

    public abstract String getAccountType();

    public synchronized void deposit(BigDecimal amount)
            throws InvalidAmountException {

        validateAmount(amount);
        balance = balance.add(amount);

        record("Deposit: +" + money(amount)
                + " | Balance: " + money(balance));
    }

    public synchronized void withdraw(BigDecimal amount)
            throws InvalidAmountException, InsufficientFundsException {

        validateAmount(amount);

        BigDecimal available = balance.subtract(getMinimumBalance());

        if (available.compareTo(amount) < 0) {
            throw new InsufficientFundsException(
                    "Insufficient funds. Maximum withdrawable amount: "
                            + money(available));
        }

        balance = balance.subtract(amount);

        record("Withdrawal: -" + money(amount)
                + " | Balance: " + money(balance));
    }

    protected BigDecimal getMinimumBalance() {
        return BigDecimal.ZERO;
    }

    protected synchronized void recordTransfer(String description) {
        record(description + " | Balance: " + money(balance));
    }

    private void record(String message) {
        String time = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        transactions.add(time + " - " + message);
    }

    static void validateAmount(BigDecimal amount)
            throws InvalidAmountException {

        if (amount == null || amount.scale() > 2
                || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException(
                    "Amount must be positive and have at most two decimal places.");
        }
    }

    protected static String money(BigDecimal amount) {
        return "INR " + amount.setScale(2, RoundingMode.HALF_UP);
    }
}