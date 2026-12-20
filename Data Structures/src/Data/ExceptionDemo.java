package Data;
import java.util.*;
public class ExceptionDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number");
		int fnum=sc.nextInt();
		System.out.println("Enter second number");
		int snum=sc.nextInt();
		
		try {
			int res=fnum/snum;
			System.out.println("Result : "+res);
		}
		catch(ArithmeticException e) {
			System.out.println("Please enter denominator as 0");
		}
		finally {
			System.out.println("Always executed to close connectioned");
		}
		System.out.println("remaining 1000 lines of code");
	}
}
