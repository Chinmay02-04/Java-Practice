package encaptulation;

public class Recharge {
	private String mobilenum;
	private String operatorname;
	private int rechargeamt;
	
	public Recharge(String mobilenum, String operatorname, int rechargeamt) {
		this.mobilenum=mobilenum;
		this.operatorname=operatorname;
		this.rechargeamt=rechargeamt;
	}
	
	public String getMobile() {
		return mobilenum;
	}
	public String getName() {
		return operatorname;
	}
	public int getAmt() {
		return rechargeamt;
	}
	
	public void setMobile() {
		if(mobilenum.length()==10) {
			System.out.println("Valid Mobile Number "+mobilenum);
		}
		else {
			System.out.println("Invalid Mobile Number "+mobilenum);
		}
	}
	public void setAmt(int rechargeAmt) {
		if(rechargeAmt>10) {
			System.out.println("Recharge can be done with "+rechargeamt);
		}
		else {
			System.out.println("Recharge cannot be done with "+rechargeamt);
		}
	}

}



