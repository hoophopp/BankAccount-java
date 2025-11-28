package EX3;

public class BankAccount {
	//balance: a double-precision number that holds the account balance.
	// id: a string that stores the account owner's identity.
	private double balance ;
	private String id;
	public BankAccount(double initialBalance, String initialId) {
		this.balance = initialBalance;
		this.id = initialId;
	}
	public BankAccount() {
		this.balance = 0;
		this.id = "anonymous";
	}
	
	
	//Note: These variables can only be accessed and modified through their getter and setter methods.
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
	    this.id = id;
	}

	//Instance methods :
		// void withdraw(double amount) is a method that allows withdrawing a strictly positive amount from
		//the account, provided the balance is at least equal to the amount (does nothing otherwise).
	
	public void withdraw(double amount) {
		if( amount > 0 && balance >= amount) {
			balance -= amount;
			
		}
	}
	
	public void deposit(double amount) {
	    if (amount > 0) {
	        balance += amount;
	    }
	}

	public void transfer(double amount, BankAccount targetacc) {
	    if (amount > 0 && this.balance >= amount) {
	        this.withdraw(amount);         // safe withdraw
	        targetacc.deposit(amount);     // safe deposit
	    }
	}

	public void display() {
	    System.out.println("Account ID: " + id + ", Balance: " + balance);
	}
	
	
	public static void main(String[] args) {
		 BankAccount account;
		 account = new BankAccount();
		  account.setId("Mohamed Kamel");
	        account.deposit(100);
	        account.deposit(50);
	        
	        account.withdraw(20);
	       double currentBalance = account.getBalance();
	       System.out.println("current balance " + currentBalance);
	       
	       BankAccount savingsAccount = new BankAccount();
	       account.transfer(100, savingsAccount);
	       
	       System.out.println("After transfer:");
	        account.display();
	        savingsAccount.display();
	}
	
	
	

}
