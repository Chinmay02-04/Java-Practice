package Data;

interface NotificationService {
	public abstract void send(String cusname,String msg);
}
class Sms implements NotificationService{
	@Override
	public void send(String cusname,String msg) {
		System.out.println("SMS Notification");
		System.out.println("Customer Name : "+cusname);
		System.out.println("Message : "+msg);
	}
	
}
class Gmail implements NotificationService{
	@Override
	public void send(String cusname,String msg) {
		System.out.println("Gmail Notification");
		System.out.println("Gmail Reguire Subject and body, Mention CC/BCC");
		System.out.println("Customer Name : "+cusname);
		System.out.println("Message : "+msg);
	}
	
}
class Whatsapp implements NotificationService{
	@Override
	public void send(String cusname,String msg) {
		System.out.println("Whatsapp Notification");
		System.out.println("Select Contact Number ");
		System.out.println("Customer Name : "+cusname);
		System.out.println("Message : "+msg);
	}
	
}