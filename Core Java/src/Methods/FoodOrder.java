package Methods;

public class FoodOrder {
	
	int OrderId;
	String customerName;
	String restaurantName;
	String foodItem;
	int quantity;
	int price;
	
	public FoodOrder(int OrderId, String customerName, String restaurantName,String foodItem, int quantity, int price) {
			this.OrderId = OrderId;
			this.customerName = customerName;
			this.restaurantName = restaurantName;
			this.foodItem = foodItem;
			this.quantity = quantity;
			this.price = price;
		}
	
	public int totalbill(int price , int quantity) {
		int totalbill=price*quantity;
		return totalbill;
	}
	
	public int discount(int totalbill) {
		if(totalbill>1000) {
			int dis=(int)(totalbill*0.15);
			return totalbill-dis;
		}
		return totalbill;
		
	}
	
	public int deliveryCharge(int totalbill) {
		if(totalbill<500) {
			int amt=totalbill+50;
			return amt;
		}
		else {
			System.out.println("Delivery is Free");
			return totalbill;
		}
	}
	
	public void display() {
		int bill=totalbill(price,quantity);
		int dis=discount(bill);
		int finalbill=deliveryCharge(dis);
		System.out.println("Order Id : "+OrderId);
		System.out.println("Customer Name : "+customerName);
		System.out.println("Restaurant Name : "+restaurantName);
		System.out.println("Food Item : "+foodItem);
		System.out.println("Quantity : "+quantity);
		System.out.println("Price : "+price);
		System.out.println("Total Bill : "+bill);
		System.out.println("Final Bill : "+finalbill);
		System.out.println("========================");
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FoodOrder f1 = new FoodOrder(101, "Chinmay", "Paradise", "Biryani", 2, 350);
	    FoodOrder f2 = new FoodOrder(102, "Jashu", "Pizza Hut", "Pizza", 3, 400);
	    FoodOrder f3 = new FoodOrder(103, "Shinu", "Dominos", "Burger", 1, 200);
	    
	    f1.display();
	    f2.display();
	    f3.display();

	}

}
