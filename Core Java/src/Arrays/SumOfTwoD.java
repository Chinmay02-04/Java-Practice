package Arrays;

public class SumOfTwoD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] a= {
				{10,20},
				{30,40},
				{50,60},
				{70,80},
		};
		for(int i=0;i<a.length;i++) {
			int sum=0;
			for(int j=0;j<a[i].length;j++) {
				sum=sum+a[i][j];
			}
			System.out.println("Sum of row "+(i+1)+" :" +sum);
			
		}

	}

}
