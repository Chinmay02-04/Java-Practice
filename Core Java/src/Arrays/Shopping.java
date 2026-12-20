package Arrays;
import java.util.Scanner;
public class Shopping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of Products ");
		int n=sc.nextInt();
		System.out.print("Enter products prices ");
		int a[]=new int[n];
		int total=0;
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int max=a[0];
		int cnt=0;
		for(int i=0;i<n;i++) {
			total=total+a[i];
			if(a[i]>1000) {
				cnt++;
			}
			if(a[i]>max) {
				max=a[i];
			}
		}
		System.out.println("Total price : "+total);
		System.out.println("Number of products costing more than ₹1,000 : "+cnt);
		System.out.print("Most expensive product : "+max);
	}

}
