package abstraction;

public abstract class Restaurant {
	String name;
	String location;
	String item;
	
	Restaurant(String name,String location, String item){
		this.name=name;
		this.location=location;
		this.item=item;
	}
	public void display() {
		System.out.println("Restaurant Name : "+name);
		System.out.println("Location : "+location);
		System.out.println("Item : "+item);
	}
	abstract void prepareFood();
}

class pizzaRestaurant extends Restaurant{
	pizzaRestaurant(String name,String location,String item){
		super(name,location,item);
	}
	@Override
	void prepareFood() {
		System.out.println(this.item+" is available");
	}
}

class biryaniRestaurant extends Restaurant{
	biryaniRestaurant(String name,String location,String item){
		super(name,location,item);
	}
	@Override
	void prepareFood() {
		System.out.println(this.item+" is famous in hyderabad");
	}
}

class bakery extends Restaurant{
	bakery(String name,String location,String item){
		super(name,location,item);
	}
	@Override
	void prepareFood() {
		System.out.println(this.item+" is available");
	}
}