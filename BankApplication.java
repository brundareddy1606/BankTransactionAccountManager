package bank;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.Scanner;

public class BankApplication {

    private static final Scanner scanner = new Scanner(System.in);
    private static final BankManager bank = new BankManager();

    public static void main(String[] args) {

        bank.addAccount(new SavingsAccount(
                "S1001",
                "Bhanu",
                new BigDecimal("5000.00"),
                new BigDecimal("4.00")));

        bank.addAccount(new CheckingAccount(
                "C1001",
                "Priya",
                new BigDecimal("3000.00"),
                new BigDecimal("500.00")));

        System.out.println("======================================");
        System.out.println(" BANK TRANSACTION & ACCOUNT MANAGER");
        System.out.println("======================================");

        boolean running = true;

        while (running) {

            showMenu();

            String choice = scanner.nextLine().trim();

            try {

                switch (choice) {

                    case "1":
                        createAccount();
                        break;

                    case "2":
                        deposit();
                        break;

                    case "3":
                        withdraw();
                        break;

                    case "4":
                        transfer();
                        break;

                    case "5":
                        checkBalance();
                        break;

                    case "6":
                        exportStatement();
                        break;

                    case "7":
                        listAccounts();
                        break;

                    case "0":
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (BankException ex) {

                System.out.println("Error: " + ex.getMessage());

            } catch (NumberFormatException ex) {

                System.out.println("Error: Enter a valid number.");

            } catch (IllegalArgumentException ex) {

                System.out.println("Error: " + ex.getMessage());

            } catch (java.io.IOException ex) {

                System.out.println("File error: " + ex.getMessage());
            }

            System.out.println();
        }

        System.out.println(
                "Thank you for using the Bank Manager.");
    }

    private static void showMenu() {

        System.out.println("1. Create account");
        System.out.println("2. Deposit money");
        System.out.println("3. Withdraw money");
        System.out.println("4. Transfer funds");
        System.out.println("5. Check balance");
        System.out.println("6. Export statement");
        System.out.println("7. List accounts");
        System.out.println("0. Exit");

        System.out.print("Enter your choice: ");
    }

    private static void createAccount() {

        System.out.print("Account number: ");
        String number = scanner.nextLine().trim();

        System.out.print("Account holder name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Opening balance: ");
        BigDecimal opening = new BigDecimal(scanner.nextLine().trim());

        System.out.print("Account type (S for Savings, C for Checking): ");
        String type = scanner.nextLine().trim().toUpperCase();

        Account account;

        if (type.equals("S")) {

            System.out.print("Annual interest rate (%): ");
            BigDecimal rate = new BigDecimal(scanner.nextLine().trim());

            account = new SavingsAccount(
                    number, name, opening, rate);

        } else if (type.equals("C")) {

            System.out.print("Minimum balance: ");
            BigDecimal minimum = new BigDecimal(scanner.nextLine().trim());

            account = new CheckingAccount(
                    number, name, opening, minimum);

        } else {

            throw new IllegalArgumentException(
                    "Account type must be S or C.");
        }

        bank.addAccount(account);

        System.out.println("Account created successfully.");
    }

    private static void deposit() throws BankException {

        System.out.print("Account number: ");
        Account account = bank.findAccount(scanner.nextLine().trim());

        System.out.print("Amount to deposit: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

        account.deposit(amount);

        System.out.println("Deposit successful.");
        System.out.println("New balance: INR " + account.getBalance());
    }

    private static void withdraw() throws BankException {

        System.out.print("Account number: ");
        Account account = bank.findAccount(scanner.nextLine().trim());

        System.out.print("Amount to withdraw: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

        account.withdraw(amount);

        System.out.println("Withdrawal successful.");
        System.out.println("New balance: INR " + account.getBalance());
    }

    private static void transfer() throws BankException {

        System.out.print("From account number: ");
        String from = scanner.nextLine().trim();

        System.out.print("To account number: ");
        String to = scanner.nextLine().trim();

        System.out.print("Amount to transfer: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

        bank.transfer(from, to, amount);

        System.out.println("Transfer successful.");
    }

    private static void checkBalance() throws BankException {

        System.out.print("Account number: ");
        Account account = bank.findAccount(scanner.nextLine().trim());

        System.out.println("Account holder: "
                + account.getHolderName());

        System.out.println("Account type: "
                + account.getAccountType());

        System.out.println("Available balance: INR "
                + account.getBalance());
    }

    private static void exportStatement()
            throws BankException, java.io.IOException {

        System.out.print("Account number: ");
        String number = scanner.nextLine().trim();

        Path file = Path.of("statement-" + number + ".txt");

        bank.exportStatement(number, file);

        System.out.println("Statement saved to: "
                + file.toAbsolutePath());
    }

    private static void listAccounts() {

        if (bank.getAccounts().isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        bank.getAccounts().values().forEach(account ->

        System.out.println(
                account.getAccountNumber() + " | "
                        + account.getHolderName() + " | "
                        + account.getAccountType() + " | INR "
                        + account.getBalance()));
    }
}