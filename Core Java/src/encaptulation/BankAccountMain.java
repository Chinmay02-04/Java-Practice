package encaptulation;

public class BankAccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount b1=new BankAccount();
		BankAccount b2=new BankAccount();
		b1.setBal(-10000);
		b2.setBal(100);
		
		System.out.println(b1.getBal());
		b1.withdraw(100);
		System.out.println(b1.getBal());
		
		System.out.println(b2.getBal());
		b2.withdraw(50);
		System.out.println(b2.getBal());

	}

}
