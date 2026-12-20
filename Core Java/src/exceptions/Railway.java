package exceptions;

public class Railway {
	
	public static void book(String passenger,int seats)throws Exception {
		if(seats<=0) {
			throw new RailwayTicketException("Seats are Unavailabe");
		}
		System.out.println("Seats are Availabe");
	}
	
	
	public static void main(String[] args) {
		try {
			book("Chinmay",2);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}

class RailwayTicketException extends Exception{
	RailwayTicketException(String msg){
		super(msg);
	}
}
