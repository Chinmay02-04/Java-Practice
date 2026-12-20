package exceptions;

public class Atm {
	static String gdate="12-02-2026";
	
	public static void card(String cardExp) {
		if(cardExp.equals("Expired")) {
			throw new AtmCardException("Card Expired");
		}
		System.out.println("Card is Valid");
		System.out.println("Transaction Successful");
	}
	
	public static void main(String[] args) {
		try {
			card("Expired");
		}
		catch(RuntimeException e) {
			System.out.println(e.getMessage());
		}
	}

}
class AtmCardException extends RuntimeException{
	AtmCardException(String msg){
		super(msg);
	}
}
