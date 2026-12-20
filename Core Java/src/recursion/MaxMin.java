package recursion;

public class MaxMin {
	
	//Maximum
	public static int maximum(int arr[],int i,int max) {
		if(i==arr.length) {
			return max;
		}
		if(arr[i]>max) {
			max=arr[i];
		}
		return maximum(arr,i+1,max);
	}
	
	//Minimum
	public static int minimum(int arr[],int i,int min) {
		if(i==arr.length) {
			return min;
		}
		if(arr[i]<min) {
			min=arr[i];
		}
		return minimum(arr,i+1,min);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,40,60,15,90,12};
		System.out.println("Maximum in an array is : "+maximum(arr,0,arr[0]));		//MAXIMUM
		
		System.out.println("Minimum element in an array : "+minimum(arr,0,arr[0]));		//MINIMUM

	}

}
