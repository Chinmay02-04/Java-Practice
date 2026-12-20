package Arrays;
import java.util.Arrays;
public class DescendingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {22, 5, 6, 88, 9};
		Arrays.sort(arr);
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}
	}

}
