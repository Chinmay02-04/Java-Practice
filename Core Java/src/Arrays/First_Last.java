package Arrays;
import java.util.Scanner;
public class First_Last {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
			System.out.println("The first Element in an array "+a[0]);
			System.out.println("The Last Element ina an array "+a[a.length-1]);
	}

}
