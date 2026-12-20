package polymorphism;

public class MovieTicket {
	int tickets;
	int price;
	int amt;
	double dis;
	double famt;
	boolean isPremium;
	
	public MovieTicket(int tickets) {
		this.tickets=tickets;
	}
	public MovieTicket(int tickets,boolean isPremium) {
		this.tickets=tickets;
		this.isPremium=isPremium;
		
	}
	public MovieTicket(int tickets,boolean isPremium,double dis) {
		this.tickets=tickets;
		this.isPremium=isPremium;
		this.dis=dis;
		
	}
	
	public void bookTicket(int tickets) {
		amt=tickets*200;
		System.out.println("Price of tickets : "+amt);
	}
	public void bookTicket(int tickets,boolean isPremium ) {
		if(isPremium==true) {
			price=tickets*350;
			System.out.println("Premium Ticket with price "+price);
		}
		else {
			bookTicket( tickets);
		}
	}
	public void bookTicket(int tickets,boolean isPremium,double dis) {
		if(isPremium==true) {
			amt=tickets*350;
		}
		else {
			amt=tickets*200;
		}
		dis=(amt*dis)/100;
		famt=amt-dis;
		System.out.println("Orginal amount :"+amt);
		System.out.println("Discount :"+dis);
		System.out.println("Final Amount : "+famt);
	}
}
