package Methods;

public class Subscription {

	int userid;
	String username;
	String plname;
	int subplan;
	int monthlyp;
	int nomonths;
	double gst;
	double famt;
	double dis;
	double tot;
	
	public Subscription(int userid,String username,String plname,int subplan, int monthlyp,int nomonths) {
		this.userid=userid;
		this.username=username;
		this.plname=plname;
		this.subplan=subplan;
		this.monthlyp=monthlyp;
		this.nomonths=nomonths;
		
	}
	public void amount() {
		tot=monthlyp*nomonths;
	}
	
	public void Discount() {
		if(nomonths>=12) {
			dis=tot*20/100;
		}
		else {
			dis=0;
		}

		tot=tot-dis;
	}
	
	public void Gst() {
		gst=tot*18/100;
		famt=tot+gst;
	}
	public void display() {
		
		amount();
		Discount();
		Gst();
		
		System.out.println("User ID : "+userid);
		System.out.println("User Name : "+username);
		System.out.println("Plane Name : "+plname);
		System.out.println("Subscription Plan : "+subplan);
		System.out.println("Monthly Plan : "+monthlyp);
		System.out.println("No of Months : "+nomonths);
		System.out.println("Subscription Amount : "+(monthlyp*nomonths));
		System.out.println("Discount : "+dis);
		System.out.println("GST : "+gst);
		System.out.println("Final Amount : "+famt);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Subscription s1=new Subscription(101, "Chinmay", "Netflix",1, 1500,13);
		Subscription s2=new Subscription(102, "Shinu", "Prime Video",2, 1700,14);
		Subscription s3=new Subscription(103, "Jashu", "Hotstar",3, 1300,11);
		
		s1.display();
		System.out.println("======================================");
		s2.display();
		System.out.println("======================================");
		s3.display();

	}

}
