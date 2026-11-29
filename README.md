Bank Transaction & Account Manager

Project Description

The Bank Transaction & Account Manager is a Java-based application that manages bank accounts and performs basic banking operations such as deposits, withdrawals, balance checking, and fund transfers.

The project uses Object-Oriented Programming concepts and provides separate account types for Savings and Checking accounts.

Features

- Create Savings and Checking accounts.
- Deposit money into an account.
- Withdraw money from an account.
- Transfer money between accounts.
- Check account balance.
- Apply savings account interest.
- Maintain minimum balance for checking accounts.
- Handle errors using custom exceptions.
- Export transaction statements to a text file.

Technologies Used

- Java 17
- Visual Studio Code
- Object-Oriented Programming
- Collections Framework
- BigDecimal for monetary calculations
- File Handling

Project Structure

BankTransactionAccountManager
│
├── README.md
│
└── src
    └── bank
        ├── Account.java
        ├── SavingsAccount.java
        ├── CheckingAccount.java
        ├── BankManager.java
        ├── BankApplication.java
        ├── BankException.java
        ├── InsufficientFundsException.java
        ├── AccountNotFoundException.java
        └── InvalidAmountException.java

Validation Rules

1. Account number must be unique.
2. Account holder name cannot be empty.
3. Deposit amount must be greater than zero.
4. Withdrawal amount must be greater than zero.
5. Withdrawal is not allowed if sufficient funds are unavailable.
6. Checking accounts must maintain the required minimum balance.
7. Savings accounts earn interest according to the given interest rate.
8. Invalid account numbers are handled using custom exceptions.

How to Compile and Run

Step 1: Open the project folder in Visual Studio Code.

Step 2: Open the terminal.

Step 3: Compile the Java files.

javac -d out src/bank/*.java

Step 4: Run the application.

java -cp out bank.BankApplication

Sample Accounts

- Account Number: S1001 – Savings Account
- Account Number: C1001 – Checking Account

Testing

The application can be tested using the following operations:

- Create an account.
- Deposit money.
- Withdraw money.
- Transfer money.
- Check account balance.
- Export transaction statement.
- Test invalid amounts and insufficient balance.

Conclusion

The Bank Transaction & Account Manager provides a simple way to perform banking operations using Java. It demonstrates inheritance, encapsulation, exception handling, collections, and file handling.

Developed By

Name: Brunda VS
Email: brundareddy1606@gmail.com