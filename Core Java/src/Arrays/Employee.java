package Arrays;
import java.util.Scanner;
public class Employee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of Employees : ");
		int n=sc.nextInt();
		int cnt=0;
		System.out.println("Enter Employee Salaries ");
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int min=a[0];
		int max=a[0];
		for(int i=0;i<n;i++) {
			if(a[i]>max) {
				max=a[i];
			}
			if(a[i]<min) {
				min=a[i];
			}
			if(a[i]>50000) {
				cnt++;
			}
		}
		System.out.println("highest salary : "+max);
		System.out.println("lowest salary : "+min);
		System.out.println("Employes salary higher than 50000 : "+cnt);
		

	}

}
