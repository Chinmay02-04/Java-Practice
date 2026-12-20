package abstraction;

public class Restaurant_Main {
	public static void main(String[] args) {
		Restaurant r;
		r=new pizzaRestaurant("Pizza Hut","Nagaram","Pizza");
		r.display();
		r.prepareFood();
		System.out.println();
		
		r=new biryaniRestaurant("Pista House","Rampally X Roads","Chicken Biryani");
		r.display();
		r.prepareFood();
		System.out.println();
		
		r=new bakery("Universal","Nethaji Nagar","Chocolate Cake");
		r.display();
		r.prepareFood();

	}


}
