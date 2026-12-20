package abstraction;

public class Subscription_Main {

	public static void main(String[] args) {
		Subscription s;
		System.out.println("===== Basic Subscription =====");
		s=new Basic(1,"Chinmay","chinmay@gmail.com","30-11-2026");
		s.display();
		s.login();
		s.content();
		s.videoQuality();
		s.devices();
		s.offlinedownloadlimit();
		s.monthlysub();
		System.out.println();
		
		System.out.println("===== Standard Subscription =====");
		s=new Standard(2,"Pranavi","pranavi@gmail.com","12-09-2026");
		s.display();
		s.login();
		s.content();
		s.videoQuality();
		s.devices();
		s.offlinedownloadlimit();
		s.monthlysub();
		System.out.println();
		
		System.out.println("===== Premium Subscription =====");
		s=new Premium(3,"Jashwanth","jashu@gmail.com","13-12-2026");
		s.display();
		s.login();
		s.content();
		s.videoQuality();
		s.devices();
		s.offlinedownloadlimit();
		s.monthlysub();
		System.out.println();
	}

}
