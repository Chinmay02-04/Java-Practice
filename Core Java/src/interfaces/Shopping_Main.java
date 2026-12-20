package interfaces;

public class Shopping_Main {

	public static void main(String[] args) {
		Shopping s=new CreditCard();
		s.payment();
		Shopping s1=new Upi();
		s1.payment();
		Shopping s2=new NetBanking();
		s2.payment();
		Shopping s3=new PayPal();
		s3.payment();
	}

}
