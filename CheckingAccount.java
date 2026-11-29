package bank;

import java.math.BigDecimal;

public class CheckingAccount extends Account {

    private final BigDecimal minimumBalance;

    public CheckingAccount(String number, String name,
            BigDecimal openingBalance,
            BigDecimal minimumBalance) {

        super(number, name, openingBalance);

        if (minimumBalance == null ||
                minimumBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Minimum balance cannot be negative.");
        }

        if (openingBalance.compareTo(minimumBalance) < 0) {
            throw new IllegalArgumentException(
                    "Opening balance must meet minimum balance.");
        }

        this.minimumBalance = minimumBalance;
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }

    @Override
    protected BigDecimal getMinimumBalance() {
        return minimumBalance;
    }
}