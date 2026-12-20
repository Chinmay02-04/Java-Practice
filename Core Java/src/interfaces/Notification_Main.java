package interfaces;

public class Notification_Main {

	public static void main(String[] args) {
		Notification n=new Email();
		n.send("chinmay@gmail.com","Email message");
		Notification n1=new Sms();
		n1.send("Shinu","SMS message");
		Notification n3=new Whatsapp();
		n3.send("Jashu","whatsapp message");
	}

}
