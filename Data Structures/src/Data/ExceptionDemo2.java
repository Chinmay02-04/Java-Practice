package Data;

public class ExceptionDemo2 {

	public static void main(String[] args) {
		
		try {
			int arr[]=new int[4];
			arr[3]=89;
			int val=90/10;
		}
		catch(ArithmeticException e) {
			System.out.println("Dont enter denominator 0");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("array index out of bound");
		}
		catch(Exception e) {
			System.out.println("error : "+e.getMessage());
		}
		finally{
			System.out.println("to close connections");
		}
		System.out.println("remaining 1000 lines codes executed");
	}
}
