package Arrays;
import java.util.Scanner;
public class SumatEvenPos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int sum=0;
		for(int i=0;i<a.length;i++) {
		if(i%2==0) {
			sum=sum+a[i];
			
		}
		
		}
		System.out.println("Sum of Elements at Even Position : "+sum);

	}

}
