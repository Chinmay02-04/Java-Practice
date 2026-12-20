package WeekDays;
import java.util.Scanner;
public class Calculator {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter First Number : ");
		int first=sc.nextInt();
		System.out.println("Enter Second Number : ");
		int second=sc.nextInt();
		System.out.println("Enter Operator");
		char operator=sc.next().charAt(0);
		switch(operator) {
		case '+': 
			int add=first+second;
			System.out.println("The Operation + for two numbers are "+add);
			break;
		case '-': 
			int sub=first-second;
			System.out.println("The Operation - for two numbers are "+sub);
			break;
		case '*': 
			int mul=first*second;
			System.out.println("The Operation * for two numbers are "+mul);
			break;
		case '/': 
			int div=first/second;
			System.out.println("The Operation / for two numbers are "+div);
			break;
		case '%': 
			int mod=first%second;
			System.out.println("The Operation % for two numbers are "+mod);
			break;
		default:
			System.out.println("Invalid Operator");
		}
	}

}
