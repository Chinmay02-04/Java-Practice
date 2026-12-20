package Data;

public class ExceptionHandlingDemo3 {
	
	public static void main(String[] args) {
		try {
			int a=78/3;
		try {
			System.out.println("Started");
			int age=89/0;
		}
		catch(ArithmeticException e) {
			System.out.println("dont enter denominator");
		}
		try {
			int dr[]=new int[7];
			dr[7]=78;
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Array out of Bound");
		}
		finally {
			System.out.println("to close connections");
		}
		}
		catch(Exception e) {
			System.out.println("Main Exception");
		}
		System.out.println("normal execution");
	}
}
