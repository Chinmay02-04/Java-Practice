package Arrays;

public class SumofColTwoD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr= {
				{10,20,30},
				{40,50,60},
				{70,80,90},
		};
		for(int i=0;i<arr.length;i++) {
			int sum=0;
			for(int j=0;j<arr[i].length;j++) {
				sum=sum+arr[j][i];
			}
			System.out.println("sum of column "+(i+1)+" "+sum);
		}

	}

}
