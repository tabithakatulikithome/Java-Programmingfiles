package banking;

public class Main {
    public static void main(String[] args) {
        // Default constructor
        BankAccount account1 = new BankAccount();
        
        BankAccount account2 = new BankAccount("8900", "Favour Claire", 9500.0,"Current");
        System.out.println("First Account Details:");
        account1.displayAccountDetails();
        System.out.println("\nSecond Account Details:");
        account2.displayAccountDetails();

        System.out.println("\nAccessing Account Details using Getters:");
        System.out.println("Account Number: " + account2.getAccountNumber());
        System.out.println("Account Holder: " + account2.getAccountHolder());
        System.out.println("Account Balance: " + account2.getBalance());
        System.out.println("Account Type: " + account2.getAccountType());

        System.out.println("\nUpdating Account Details using Setters:");
        account2.setAccountNumber("8901");
        account2.setAccountHolder("Amos Johnson");
        account2.setAccountType("Savings");
   
        //System.out.println("\nDepositing and Withdrawing Funds:");
        account2.deposit(2580.0);
        account2.withdraw(1400.0);

       System.out.println("Testing Invalid Operations:");
        account2.deposit(-500.0); 
        account2.withdraw(20000.0); 
        
         System.out.println("\nFinal Account Details:");
        account2.displayAccountDetails();
}
}  