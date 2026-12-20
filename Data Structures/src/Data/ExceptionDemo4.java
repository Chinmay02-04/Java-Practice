package Data;

public class ExceptionDemo4 {
	
	public static void main(String[] args) {
		
		try {
		int a[]=new int[5];
		a[3]=90/10;
		String s="welcome";//null
		int val=Integer.parseInt(s);
		System.out.println(s.length());
		int index=s.charAt(31);
		Object obj="hell";
		Integer data=(Integer)obj;
		System.out.println("No errors : "+val+" "+index+" "+data+" "+s);
		}
	catch(ArrayIndexOutOfBoundsException e) {
		System.out.println("Array is out of bound");
	}
		catch(NumberFormatException e) {
			System.out.println("convert String to number");
		}
		catch(NullPointerException e) {
			System.out.println("cant find length of null");
		}
		catch(ClassCastException e) {
			System.out.println("cant type cast of the object");
		}
		catch(ArithmeticException e) {
			System.out.println("Dont enter denominator as 0");
		}
		catch(StringIndexOutOfBoundsException e) {
			System.out.println("String is beyond exception");
		}
		finally {
			System.out.println("close connection");
		}
			System.out.println("Remaining 1000 lines of code");
	}
	}

