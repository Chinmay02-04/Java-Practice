package abstraction;

public abstract class Subscription {
	int subid;
	String cname;
	String email;
	String date;
	
	Subscription(int subid,String cname,String email,String date){
		this.subid=subid;
		this.cname=cname;
		this.email=email;
		this.date=date;
	}
	public void display() {
		System.out.println("Subscriber ID : "+subid);
		System.out.println("Customer Name : "+cname);
		System.out.println("Email : "+email);
		System.out.println("Date : "+date);
	}
	
	void login() {
		System.out.println("Login Successfull");
	}
	void content() {
		System.out.println("Video content.....");
	}
	abstract void videoQuality();
	abstract void devices();
	abstract void offlinedownloadlimit();
	abstract double monthlysub();
}

class Basic extends Subscription{
	Basic(int subid,String cname,String email,String date){
		super(subid,cname,email,date);
	}
	@Override
	void videoQuality() {
		System.out.println("Video Quality: 480p");
	}
	@Override
	void devices() {
		System.out.println("Supported Devices: 1");
	}
	@Override
	void offlinedownloadlimit() {
		System.out.println("Offline Downloads: 2 videos");
	}
	@Override
	double monthlysub() {
		return 199;
	}
}

class Standard extends Subscription{
	Standard(int subid,String cname,String email,String date){
		super(subid,cname,email,date);
	}
	@Override
	void videoQuality() {
		System.out.println("Video Quality: 1080p");
	}
	@Override
	void devices() {
		System.out.println("Supported Devices: 2");
	}
	@Override
	void offlinedownloadlimit() {
		System.out.println("Offline Downloads: 5 videos");
	}
	@Override
	double monthlysub() {
		return 399;
	}
}

class Premium extends Subscription{
	Premium(int subid,String cname,String email,String date){
		super(subid,cname,email,date);
	}
	@Override
	void videoQuality() {
		System.out.println("Video Quality: 4K");
	}
	@Override
	void devices() {
		System.out.println("Supported Devices: 4");
	}
	@Override
	void offlinedownloadlimit() {
		System.out.println("Offline Downloads: 10 videos");
	}
	@Override
	double monthlysub() {
		return 599;
	}
}

