package Banking;

public class Main {
    public static void main(String[] args) { BankAccount account1 = new BankAccount(
            "1001", "John", "Savings", 5000
        );
BankAccount account2 = new BankAccount(
            "1002", "Mary", "Current", 10000
        );
        BankAccount account3 = new BankAccount();
 System.out.println("Account Holder: " +   account1.getAccountHolder());
  System.out.println("Balance: " +account1.getBalance());
  account1.setAccountHolder("John Kamau");
  account1.setAccountType("Current");
  account1.deposit(2000);
  account1.withdraw(1000);
  account1.deposit(-500);
  account1.withdraw(20000);
  account1.displayAccountDetails();
        account2.displayAccountDetails();
        account3.displayAccountDetails();
    }
}


 