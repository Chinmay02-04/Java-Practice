package encaptulation;

public class Ott {

	private int id;
	private String name;
	private String email;
	private String plan;
	private String exp;
	
	public int getid() {
		return id;
	}
	public String getname() {
		return name;
	}
	public String getemail() {
		return email;
	}
	public String getplan() {
		return plan;
	}
	public String getexp() {
		return exp;
	}
	
	public void setid(int id) {
		if(id>0) {
		this.id=id;
		}
		else {
			System.out.println("Invalid Subsciber Id");
		}
	}
	public void setname(String name) {
		if(name!=null) {
			this.name=name;
		}
		else {
			System.out.println("Invalid name");
		}
	}
	public void setemail(String email) {
		if(email!=null && email.contains("@")) {
		this.email=email;
		}
		else {
			System.out.println("Invalid email");
		}
	}
	public void setplan(String plan) {
		if(plan!=null && (plan.equals("Basic")||plan.equals("Standard")||plan.equals("Premium"))) {
			this.plan=plan;
		}
		else {
			System.out.println("Invalid Plan");
		}
	}
	public void setexp(String exp) {
		if(exp!=null) {
			this.exp=exp;
		}
		else {
			System.out.println("Invalid Expiry Date");
		}
	}
	
}
