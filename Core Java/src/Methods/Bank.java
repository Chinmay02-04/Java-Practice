package Methods;

public class Bank {
	double balance=20000;
	
	public void checkBalance() {
		System.out.println("Available Balance : "+balance);
	}
	
	public double deposit(double amount) {
		balance=balance+amount;
		System.out.println("Amount Deposited : "+amount);
		System.out.println("Updated Amount : "+balance);
		return amount;
	}
	public double withdraw(double amount) {
		if(amount<balance) {
		balance=balance-amount;
		System.out.println("Amount Withdrawn : "+amount);
		System.out.println("Udated Balance : "+balance);
		}
		else {
			System.out.println("Insufficient Balance");
		}
		return amount;
	}
	public void displayMenu() {
		System.out.println("====ATM====");
		System.out.println("1.Check Balance");
		System.out.println("2.Deposit");
		System.out.println("3.Withdraw");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank b=new Bank();
		b.displayMenu();
		b.checkBalance();
		b.deposit(10000);
		b.withdraw(1500);
		b.checkBalance();
		

	}

}
