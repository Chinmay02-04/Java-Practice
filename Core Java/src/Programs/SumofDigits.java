package Programs;
import java.util.Scanner;
public class SumofDigits {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		int sum=0;
		while(n>0) {
			int rem=n%10;	//example n=123 remainder is 3(one number that is last number is extracted)
			sum=sum+rem;	//3 added to it
			n=n/10;			//remove last digit 3 (no need of last after taking one number)i.e 12
		}
		System.out.println(sum);
	}

}
