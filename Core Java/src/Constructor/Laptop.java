package Constructor;
							//Copy Constructor
public class Laptop {
	
String brand;
String model;
int price;

public Laptop(String bd,String ml,int pe) {			//Parameterized Constructor
	brand=bd;
	model=ml;
	price=pe;
}

public Laptop(Laptop l) {					//Copy Constructor
	brand=l.brand;
	model=l.model;
	price=l.price;
}


public void display() {
	System.out.println("Brand : "+brand);
	System.out.println("Model : "+model);
	System.out.println("price : "+price);
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Laptop l=new Laptop("Dell","Inspiron 15",62000);
		Laptop l2=new Laptop(l);
		System.out.println("Laptop 1");
		l.display();
		System.out.println();
		System.out.println("Laptop 2");
		l2.display();

	}

}
