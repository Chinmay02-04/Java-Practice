package polymorphism;

public class MovieTicketMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MovieTicket t=new MovieTicket(2);
		t.bookTicket(2);
		t.bookTicket(2,true);
		t.bookTicket(2, false, 10);

	}

}
