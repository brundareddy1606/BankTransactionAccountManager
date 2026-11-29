package bank;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingsAccount extends Account {

    private final BigDecimal annualInterestRate;

    public SavingsAccount(String number, String name,
            BigDecimal openingBalance,
            BigDecimal annualInterestRate) {

        super(number, name, openingBalance);

        if (annualInterestRate == null ||
                annualInterestRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Interest rate cannot be negative.");
        }

        this.annualInterestRate = annualInterestRate;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    public BigDecimal calculateAnnualInterest() {

        return getBalance()
                .multiply(annualInterestRate)
                .divide(new BigDecimal("100"), 2,
                        RoundingMode.HALF_UP);
    }
}