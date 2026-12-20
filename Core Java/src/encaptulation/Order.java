package encaptulation;

public class Order {
	private int orderid;
	private String cusname;
	private int totamt;
	private String orderstatus;
	
	public int getid() {
		return orderid;
	}
	
	public String getname() {
		return cusname;
	}
	
	public int getamt() {
		return totamt;
	}
	
	public String getstatus() {
		return orderstatus;
	}
	
	public void setid(int orderid) {
		this.orderid=orderid;
	}
	
	public void setname(String cusname) {
		this.cusname=cusname;
	}
	
	public void setamt(int totamt) {
		if(totamt>=0) {
			this.totamt=totamt;
		}
		else {
			System.out.println("Amount cannot be Negative "+totamt);
		}
	}
		
	public void setstatus(String orderstatus) {
		if(orderstatus!=null &&
				(orderstatus.equals("Pending") || 
				orderstatus.equals("Preparing") || 
				orderstatus.equals("Delivered") || 
				orderstatus.equals("Cancelled"))){
			this.orderstatus=orderstatus;
		}
		else {
			System.out.println("Invalid Order Status "+orderstatus);
		}
	}

}
