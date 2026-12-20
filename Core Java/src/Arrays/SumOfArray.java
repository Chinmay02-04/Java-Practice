package Arrays;

public class SumOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,20,30,40,50};
		int sum=0;
		for(int i=0;i<a.length;i++) {
			sum=sum+a[i];	//sum+=a[i];
		}
		System.out.println(sum);

	}

}
