package Arrays;
import java.util.Scanner;
public class ArrayFromUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Size ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<size;i++) {
			System.out.print("Enter Elements "+i);
			arr[i]=sc.nextInt();
			
		}
		for(int i=0;i<size;i++) {
			System.out.println(arr[i]+" ");
		}
		

	}

}
