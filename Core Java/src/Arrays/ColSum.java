package Arrays;
import java.util.Scanner;
public class ColSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int row_size=sc.nextInt();
		int col_size=sc.nextInt();
		int a[][]=new int[row_size][col_size];
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
			a[i][j]=sc.nextInt();
		}
		}
		
		for(int i=0;i<col_size;i++) {
			int sum=0;
			for(int j=0;j<row_size;j++) {
				sum=sum+a[j][i];
			}
			System.out.println(sum);
		}
		
		//we can use this also
		
		/*for(int j=0;j<col_size;j++) {				
		
			int sum=0;
			for(int i=0;i<row_size;i++) {
				sum=sum+a[i][j];
			}
			System.out.println("sum of column "+(j+1)+" "+sum);
		}*/

	}

}
