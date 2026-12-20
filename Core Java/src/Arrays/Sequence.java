package Arrays;

public class Sequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []a= {1,2,5,10,17};
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]);
			if(i<a.length-1) {
				System.out.print(",");
			}
		}
	}
}
