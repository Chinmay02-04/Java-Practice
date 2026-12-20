package Arrays;
import java.util.Scanner;
public class Sum_Avg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		double avg=0;
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0;i<a.length;i++) {
			sum=sum+a[i];
		}

	}

}
