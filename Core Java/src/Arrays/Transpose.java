package Arrays;
import java.util.Scanner;
public class Transpose {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int row_size=sc.nextInt();
		int col_size=sc.nextInt();
		int a[][]=new int[row_size][col_size];
		for(int i=0;i<row_size;i++) {
			for(int j=0;j<col_size;j++) {
			a[i][j]=sc.nextInt();
			}
		}
		
		for(int j=0;j<col_size;j++) {
			for(int i=0;i<row_size;i++) {
					System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		

	}

}
