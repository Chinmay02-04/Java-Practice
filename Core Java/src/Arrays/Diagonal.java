package Arrays;
import java.util.Scanner;
public class Diagonal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum1=0,sum2=0;
		Scanner sc=new Scanner(System.in);
		int row_size=sc.nextInt();
		int col_size=sc.nextInt();
		int a[][]=new int [row_size][col_size];
		for(int i=0;i<row_size;i++) {
			for(int j=0;j<col_size;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		System.out.println("First Diagonal");
		for(int i=0;i<row_size;i++) {
			for(int j=0;j<col_size;j++) {
				if(i==j) {
					System.out.print(a[i][j]+" ");
					sum1=sum1+(a[i][j]);
					
				}
			}
		}
		System.out.println();
		
		System.out.println("Sum of first diagonal "+sum1);
		
		System.out.println();
		System.out.println("Second Diagonal");
		for(int i=0;i<row_size;i++) {
			for(int j=0;j<col_size;j++) {
				if(i+j==col_size-1) {
					System.out.print(a[i][j]+" ");
					sum2=sum2+(a[i][j]);
					
				}
			}
		}
		System.out.println();
		System.out.println("Sum of second diagonal "+sum2);

	}

}
