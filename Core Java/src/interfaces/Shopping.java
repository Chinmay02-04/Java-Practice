package interfaces;

public interface Shopping {
	void payment();
}

class CreditCard implements Shopping{
	@Override
	public void payment() {
		System.out.println("Pay Using Credit Card");
	}
}

class Upi implements Shopping{
	@Override
	public void payment() {
		System.out.println("Pay Using UPI");
	}
}

class NetBanking implements Shopping{
	@Override
	public void payment() {
		System.out.println("Pay Using NetBanking");
	}
}

class PayPal implements Shopping{
	@Override
	public void payment() {
		System.out.println("Pay using PayPal");
	}
}
