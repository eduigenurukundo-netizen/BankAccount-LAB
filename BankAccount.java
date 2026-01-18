package Bank;

public class BankAccount {
	private String accountHolder;

    private double balance;

    private String accountNumber;

    protected String accountStatus;

    // Constructor to initialize account details

    public BankAccount(String accountHolder, String accountNumber, double initialDeposit) {

        this.accountHolder = accountHolder;

        this.accountNumber = accountNumber;

        this.balance = initialDeposit;

    }

    public void freezeAccount() {
        accountStatus = "Frozen";
    }

    // Getter for accountHolder (Information Hiding)

    public String getAccountHolder() {

        return accountHolder;

    }


    // Getter for balance

    public double getBalance() {

        return balance;

    }


    // Method to deposit money

    public void deposit(double amount) {

        if (amount > 0) {

            balance += amount;

            System.out.println("Deposited: $" + amount);

        } 
        
        
        else {

            System.out.println("Invalid deposit amount.");

        }

    }


    // Method to withdraw money

    public void withdraw(double amount) {

        if (amount <= balance && amount > 0) {

            balance -= amount;

            System.out.println("Withdrew: $" + amount);

        } else if (amount <= 0) {

            System.out.println("Invalid withdrawal amount.");

        }
        else if (amount <1000) {

            System.out.println("you are not allowed to withdraw more than $1000 at time");

        }
        
        
        else  {
        	
        	balance -= amount;
            System.out.println("Withdrew: $" + amount);

          if  (balance < 0) {
        	   balance -= 10;
               System.out.println("Overdraft fee of $10 charged.");
        
        	  }
          }
        }
            
    // Method to print account information

    public void printAccountDetails() {

        System.out.println("Account Holder: " + accountHolder);

        System.out.println("Account Number: " + accountNumber);

        System.out.println("Current Balance: $" + balance);
    }
   


	}



