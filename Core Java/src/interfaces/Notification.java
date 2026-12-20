package interfaces;

public interface Notification {
	void send(String receiver,String message);
}
class Email implements Notification{
	public void send(String receiver,String message) {
		System.out.println("Receiver : "+receiver);
		System.out.println("Message : "+message);
	}
}

class Sms implements Notification{
	public void send(String receiver,String message) {
		System.out.println("Receiver : "+receiver);
		System.out.println("Message : "+message);
	}
}

class Whatsapp implements Notification{
	public void send(String receiver,String message) {
		System.out.println("Receiver : "+receiver);
		System.out.println("Message : "+message);
	}
}
