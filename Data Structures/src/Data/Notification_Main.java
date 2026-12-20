package Data;


public class Notification_Main {
			public static void main(String[] args) {
				NotificationService n=new Sms();
				n.send("Chinmay","OTP for your order is 1987");
				System.out.println();
				NotificationService n1=new Gmail();
				n1.send("Shinu","Leave request...");
				System.out.println();
				NotificationService n3=new Whatsapp();
				n3.send("Jashu","Hello");
			}

		}

