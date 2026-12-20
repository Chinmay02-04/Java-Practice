package Chaining;

public class FoodOrder {
	
	int orderid;
	String restaurant;
	String fooditem;
	String deladd;
	
	public FoodOrder(int orderid) {
		this.orderid=orderid;
		System.out.println("Food Order Started");
	}
	public FoodOrder(int orderid,String restaurant) {
		this(orderid);
		this.restaurant=restaurant;
	}
	public FoodOrder(int orderid,String restaurant,String fooditem) {
		this(orderid,restaurant);
		this.fooditem=fooditem;
	}
	public FoodOrder(int orderid,String restaurant,String fooditem,String deladd) {
		this(orderid,restaurant,fooditem);
		this.deladd=deladd;
	}
	public void display() {
		System.out.println("Order ID : "+orderid);
		System.out.println("Restaurant : "+restaurant);
		System.out.println("Food Item : "+fooditem);
		System.out.println("Delivery Address : "+deladd);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FoodOrder f=new FoodOrder(1001, "Paradise", "Chicken Biryani", "Hyderabad");
		f.display();
	}

}
