package Arrays;
import java.util.Scanner;
public class Marks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int total=0;
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int max=a[0];
		int min=a[0];
		for(int i=0;i<n;i++) {
			total=total+a[i];
			if(a[i]>max) {
				max=a[i];
			}
			if(a[i]<min) {
				min=a[i];
			}
			
		}
		System.out.println("total marks : "+total);
		System.out.println("Average Marks : "+total/n);
		System.out.println("Highest Marks : "+max);
		System.out.println("Lowest Marks : "+min);
		

	}

}
