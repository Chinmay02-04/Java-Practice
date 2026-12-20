package Arrays;

import java.util.Scanner;

public class Pattern_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row size ");
		int row_size=sc.nextInt();
		System.out.println("Enter column size");
		int col_size=sc.nextInt();
		for(int i=1;i<=row_size;i++) {					// outer for loop - row
			for(int j=1;j<=col_size;j++) {				// inner for loop - column
				System.out.print(i+" ");
			}
			System.out.println();
		}
	}

}
// output 1 1 1 1
//		  2 2 2 2
//		  3 3 3 3




//for output1 2 3 4									use (System.out.print(j+" ");
	//		1 2 3 4
	//		1 2 3 4
	//		1 2 3 4