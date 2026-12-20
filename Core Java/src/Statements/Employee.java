package Statements;
import java.util.Scanner;
public class Employee {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Performance Score ");
	int score=sc.nextInt();
	if(score>=90) {
		System.out.println("Outstanding");
	}
		else if(score>=80 && score<=89) {
			System.out.println("Excellent");
		}
		else if(score>=70 && score<=79) {
			System.out.println("Good");
		}
		else if(score>=60 && score<=69) {
			System.out.println("Average");
		}
		else {
			System.out.println("Needs Improvement");
		}
	}

}
