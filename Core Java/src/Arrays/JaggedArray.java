package Arrays;

public class JaggedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[][] a= {
				{10,20},
				{30,45,67},
				{34,56,76,89},
		};
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
	}

}
