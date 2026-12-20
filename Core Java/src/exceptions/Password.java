package exceptions;

public class Password {
	public static void valid(String password)throws InvalidPasswordException{
		if(password.length()<8) {
			throw new InvalidPasswordException("Invalid Password");
		}
		System.out.println("Valid Password");
	}
	public static void main(String[] args) {
		try {
		valid("chinmay");
		}catch(Exception e){
			System.out.println(e.getMessage());
		}
	}
	

}
