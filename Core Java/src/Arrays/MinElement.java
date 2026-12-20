package Arrays;

public class MinElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr= {10,20,30,40,50};
		int small=arr[0];
		for(int i=0;i<arr.length;i++) {
			if (i<small) {
				small=arr[i];
			}
		}
		System.out.println(small);
	}

}
