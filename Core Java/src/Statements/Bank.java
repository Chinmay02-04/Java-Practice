package Statements;
import java.util.Scanner;
public class Bank {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter balance");
		double bal=sc.nextDouble();
		System.out.print("Enter Amount");
		double tamt=sc.nextDouble();
		System.out.print("Enter Account Status (true/false): ");
        boolean status = sc.nextBoolean();
		if(!status) {
			System.out.println("Account Inactive");
		}
			else {
				if(status && bal>=tamt) {
			System.out.println("Transaction Successful");
		}
		else{
			System.out.println("Insufficient Balance");
		}
		}
		sc.close();
	}
	}

