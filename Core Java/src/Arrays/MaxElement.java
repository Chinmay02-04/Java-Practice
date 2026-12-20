package Arrays;
public class MaxElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int []arr= {10,20,30,40,50};
	int big=arr[0];
	for(int i=1;i<arr.length;i++) {
		if (arr[i]>big) {
			big=arr[i];
		}
	}
	System.out.println(big);
	}

}
