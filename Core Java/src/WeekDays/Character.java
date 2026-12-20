package WeekDays;

import java.util.Scanner;

public class Character {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Grade : ");
		char grade=sc.next().charAt(0);
		switch(grade) {
		case 'A','a': 
			System.out.print("Excellent");
			break;
		case 'B','b': 
			System.out.print("Good");
			break;
		case 'C','c': 
			System.out.print("Average");
			break;
		case 'F','f': 
			System.out.print("Fail");
			break;
		default : 
			System.out.print("Invalid");
	
		}
	}

}
