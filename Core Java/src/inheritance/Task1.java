package inheritance;


class Payment{
	void processPayment(double amount) {
	}
}

class UPIPayment extends Payment{
	@Override
	void processPayment(double amount) {
	System.out.println("Processing UPI Payment : Rs."+(int)amount);
	}
}

class CreditCardPayment extends Payment{
	@Override
	void processPayment(double amount) {
	System.out.println("Processing Credit Card Payment : Rs."+(int)amount);
	}
	
}

class NetBankingPayment extends Payment{
	@Override
	void processPayment(double amount) {
	System.out.println("Processing Net Banking Payment : Rs."+(int)amount);
	}
	
}



public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Payment p=new UPIPayment();
		p.processPayment(5000);
		Payment p1=new CreditCardPayment();
		p1.processPayment(5000);
		Payment p2=new NetBankingPayment();
		p2.processPayment(5000);
	}

}
