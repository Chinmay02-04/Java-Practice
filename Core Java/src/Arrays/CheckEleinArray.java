package Arrays;
import java.util.Scanner;
public class CheckEleinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int key=sc.nextInt();
		boolean found=false;
		for(int i=0;i<a.length;i++) {
			if(key==a[i]) {
				found=true;
				break;
			}
		}
		if(found) {
			System.out.println("The Element "+key+" is present in array.");
		}
		else {
			System.out.println("The Element "+key+" is not present in the array.");
		}

	}

}
