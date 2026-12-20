package Statements;

import java.util.Scanner;

public class AtmPin {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int pin=2004;
		double balamt=100000;
		System.out.print("Enter your pin");
		int epin=sc.nextInt();
		if(epin==pin) {
			System.out.print("Enter amount");
			double amt=sc.nextInt();
			if(amt<=balamt && amt>0) {
			System.out.println("Collect Your Cash");
		}
		else {
			System.out.println("Insufficient balance");
		}
	}
		else {
			System.out.println("Incorrect pin");
		}
		
	}

}
