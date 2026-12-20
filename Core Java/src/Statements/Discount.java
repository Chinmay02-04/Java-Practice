package Statements;
import java.util.Scanner;
public class Discount {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Purchase Amount");
	int amt=sc.nextInt();
	System.out.println("Premium Member True/False");
	boolean premium=sc.nextBoolean();
	int dis=0;
	if(premium==true) {
	if(amt>10000) {
		dis=20;
	}
	else {
		if(amt>5000) {
			dis=10;
		}
	}
	}

	else if(amt>10000){
			dis=10;
		}
		else {
			if(amt>5000) {
				dis=5;
			}
		}
	int disamt=(amt*dis)/100;
	int finalamt=amt-disamt;
		System.out.println("item amount "+amt);
		System.out.println("discount "+dis);
		System.out.println("amount after discount "+finalamt);
	
	}
}
