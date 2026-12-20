package WeekDays;

import java.util.Scanner;

public class Atm {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("===== ATM MENU =====");
		System.out.println("1. Check Balance\n 2. Deposit Money \n 3. Withdraw Money\n 4. Mini Statement\n 5. Exit\n");
		System.out.println("Enter Your Choice");
		int choice=sc.nextInt();
		double bal=25000;
		switch(choice) {
		case 1: 
			System.out.print("Your balance is "+bal);
			break;
		case 2: 
			System.out.println("Enter amount to deposit");
			double depo=sc.nextInt();
			System.out.println("amount "+depo+" is deposited");
			double avail=bal+depo;
			System.out.println("Total available balance is "+avail);
			break;
		case 3: 
			System.out.println("Enter amount to withdraw");
			double wit=sc.nextInt();
			System.out.println("amount "+wit+" is withdrawn from your account");
			double availa=bal-wit;
			System.out.println("Total available balance is "+availa);
			break;
		case 4: 
			System.out.print("Displaying mini statement...");
			break;
		case 5:
			System.out.print("Thank you for using our ATM.");
		default : 
			System.out.print("Invalid Choice");
	
		}
	}

}
