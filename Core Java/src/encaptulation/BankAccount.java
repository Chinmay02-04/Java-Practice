package encaptulation;

public class BankAccount {
	private int bal;
	
	public int getBal() {
		return bal;
	}
	
	public void setBal(int bal) {
		if(bal>0) {
			this.bal=bal;
		}
	}

	
	public void withdraw(int amt) {
		if(bal>amt) {
			bal=bal-amt;
			setBal(bal);
			System.out.println("Withdraw Successfull "+amt);
		}
		else {
			System.out.println("Insufficient Balance");
		}
	}
}


