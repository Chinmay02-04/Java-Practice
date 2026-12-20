package Arrays;
import java.util.Scanner;
public class Pattern1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row size ");
		int row_size=sc.nextInt();
		System.out.println("Enter column size");
		int col_size=sc.nextInt();
		for(int i=1;i<=row_size;i++) {					// outer for loop - row
			for(int j=1;j<=col_size;j++) {				// inner for loop - column
				System.out.print("* ");
			}
			System.out.println();
		}
		

	}

}



