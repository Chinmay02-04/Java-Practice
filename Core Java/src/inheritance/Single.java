package inheritance;

class Vehicle{
	Vehicle(){
		System.out.println("This is a Vehicle");
	}
}
class Car extends Vehicle {
	Car(){
	System.out.println("This is a Car");
	}
}


public class Single {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c=new Car();

	}

}
