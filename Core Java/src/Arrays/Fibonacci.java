package Arrays;
import java.util.Scanner;
public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n=sc.nextInt();
		int f1=0;
		int f2=1;
		int f3;
		for(int i=1;i<=n;i++) {
			System.out.print(f1+" ");
			f3=f1+f2;
			f1=f2;
			f2=f3;
		}

	}

}
