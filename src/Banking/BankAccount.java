package Banking;

public class BankAccount {private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;
     public BankAccount() {
        accountNumber = "0000";
        accountHolder = "Unknown";
        accountType = "Savings";
        balance = 0.0;
    }
     public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
    }
     public String getAccountNumber() {
        return accountNumber;
    }
    public String getAccountHolder() {
        return accountHolder;
    }
    public String getAccountType() {
        return accountType;
    }
    public double getBalance() {
        return balance;
    }
    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Invalid account holder name!");
        }
    }
     public void setAccountType(String accountType) {
        if (accountType != null &&
            (accountType.equalsIgnoreCase("Savings") ||
             accountType.equalsIgnoreCase("Current"))) {
            this.accountType = accountType;
        } else {
            System.out.println("Invalid account type!");
        }
    }
     public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }
 public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful!");
        }
    }
 public void displayAccountDetails() {
        System.out.println("\n--- ACCOUNT DETAILS ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: Ksh " + balance);
    }
}
