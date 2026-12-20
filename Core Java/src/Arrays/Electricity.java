package Arrays;
import java.util.Scanner;
public class Electricity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int bill[]=new int[n];
		for(int i=0;i<n;i++) {
			System.out.print("Customer "+(i+1)+" :");
			int units=sc.nextInt();
		
		
		if(units>=0 && units<=100) {
			bill[i]=units*2;
		}
		else if(units>=101 && units<=200) {
			bill[i]=units*3;
		}
		else if(units>=201 && units<=300) {
			bill[i]=units*5;
		}
		else {
			bill[i]=units*7;
		}
		
		}
		for(int i=0;i<n;i++) {
		System.out.println("customer "+(i+1)+"bill : "+bill[i]);
		}
		//System.out.println();
		
 
	}

}
