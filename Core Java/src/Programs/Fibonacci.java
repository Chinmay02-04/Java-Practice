package Programs;
import java.util.Scanner;
public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int f1=0;
		int f2=1;
		int i=1;
		while(i<=n) {
			System.out.print(f1+" ");
			int f3=f1+f2;
			f1=f2;
			f2=f3;
			i++;
			
		}

	}

}
