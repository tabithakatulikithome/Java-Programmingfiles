package banking;

public class BankAccount {

    // Attributes
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private String accountType;

    public BankAccount() {
        accountNumber = "0001";
        accountHolder = "Default Holder";
        balance = 0.0;
        accountType = "Savings";
    }

    public BankAccount(String accountNumber, String accountHolder,
                       double balance, String accountType) {
        this.accountNumber = "0000";
        this.accountHolder = "Unknown";
        this.accountType = "Savings";
        this.balance = 0.0;

        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0.0;
            System.out.println("Initial balance cannot be negative. Balance is set to 0.0");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber != null && !accountNumber.trim().isEmpty()) {
            this.accountNumber = accountNumber;
        } else {
            System.out.println("Account number cannot be empty!");
        }
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Account holder name cannot be empty!");
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null && accountType.equalsIgnoreCase("Savings")) {
            this.accountType = "Savings";

        } else if (accountType != null && accountType.equalsIgnoreCase("Current")) {
            this.accountType = "Current";

        } else {
            System.out.println("Account type must be Savings or Current!");
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit: "+ amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal: " + amount);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds!");
        }
    }

    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
        System.out.println("Account Type: " + accountType);
    }
}