package Bank;

public class main {

	public static void main(String[] args) {
		BankAccount account1 = new BankAccount("Elisha Benson", "12345", 500.0);

        account1.printAccountDetails();

        System.out.println("Account Holder: " + account1.getAccountHolder());
        System.out.println("Balance: $" + account1.getBalance());
        
        System.out.println("Account Status: " + account1.accountStatus);
        
        // Test deposit

        account1.deposit(200.0);

        account1.printAccountDetails();


        // Test withdrawal

        account1.withdraw(100.0);

        account1.printAccountDetails();


        // Test invalid withdrawal

        account1.withdraw(700.0); // Insufficient funds


        // Loop to demonstrate multiple deposits and withdrawals

        for (int i = 1; i <= 3; i++) {

            account1.deposit(50 * i); // Deposit increasing amounts

            account1.withdraw(20 * i); // Withdraw increasing amounts

            account1.printAccountDetails();

        }


        // Show final balance after loop

        System.out.println("Final Balance: $" + account1.getBalance());
    
	
	while (account1.getBalance() < 1000) {
        account1.deposit(50);
    }
    System.out.println("Balance after while loop deposits: $" + account1.getBalance());
	
    do {
        account1.withdraw(100);
    } while (account1.getBalance() >= 500);
    
    System.out.println("Balance after do-while loop withdrawals: $" + account1.getBalance());
}
}



