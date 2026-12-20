package Data;
import java.util.Arrays;
public class ArrayMenthod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {38,43,67,23};
		System.out.println(Arrays.toString(arr));
		
		int arr1[]= {23,56,43,89,67,12};
		System.out.println("Order : "+Arrays.toString(arr1));
		Arrays.sort(arr1);												//sort
		System.out.println("Sorted Array : "+Arrays.toString(arr1));
		
		int a[]= {10,20,30};
		int b[] = {10,20,30};
		System.out.println(Arrays.equals(a,  b));   //check content are equal - output in true or false
		System.out.println(Arrays.compare(a, b));	//check lexographical order
		
		int arr2[]= {10,20,30,40,50};
		int idx=Arrays.binarySearch(arr2,40);		//binary search
		System.out.println("Index : "+idx);
		
		int arr3[]=new int[5];
		Arrays.fill(arr3,7);				//fill array
		System.out.println(Arrays.toString(arr3));
		
		int arr4[]= {11,22,33,44,55};
		int copy[]=Arrays.copyOf(arr4,4);			//copy array to another array
		System.out.println(Arrays.toString(copy));
		int copyrange[]=Arrays.copyOfRange(arr4, 0, 8);		//copy array to another array based on start and ending indexes
		System.out.println(Arrays.toString(copyrange));
		
		
	}

}
