package exceptions;

public class Shopping {
	public static void Order(int id,int quantity ) {
		if(quantity>3) {
			throw new OnlineShoppingException("Stock Unavailabe");
		}
		System.out.println("Order id : "+id+"\nOrder Placed Successfully");
	}
	public static void main(String[] args) {
		try {
		Order(1,5);
		}
		catch(RuntimeException e) {
			System.out.println(e.getMessage());
		}
	}

}
