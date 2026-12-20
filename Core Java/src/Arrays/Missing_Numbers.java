package Arrays;
import java.util.Scanner;
public class Missing_Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int cnt=0;
		for(int i=1;i<=100;i++) {
			if(i==a[i]) {
				cnt++;
				break;
			}
		}
		if(cnt==0) {
			System.out.println();
		}
		

	}

}
