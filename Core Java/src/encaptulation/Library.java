package encaptulation;

public class Library {
	private int bookid;
	private int overduedays;
	
	public int getid() {
		return bookid;
	}
	public int getdue() {
		return overduedays;
	}
	public void setid(int bookid) {
		this.bookid=bookid;
	}
	public void setdue(int overduedays) {
		this.overduedays=overduedays;
	}
	
	public int fineBydays(int days) {
		int fine=days*5;
		if(fine>1000) {
			return 1000;
		}
		return fine;
	}
	public int fixed() {
		return 10;
	}
	public int fixedbydays_fixed(int days) {
		int fine=(days*5)+10;
		if(fine>1000) {
			return 1000;
		}
		return fine;
	}
	
}
