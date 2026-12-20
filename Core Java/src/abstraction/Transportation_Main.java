package abstraction;

public class Transportation_Main {

	public static void main(String[] args) {
		Transportation t;
		
		System.out.println("==== Bike ====");
		t=new BikeRide("Ram","TS09AB1234","Uppal","Ecil");
		t.rideDetails();
		System.out.println("Fare : "+t.calculateFare());
		System.out.println();
		
		System.out.println("==== Car ====");
		t=new CarRide("Sam","TS62XY2365","Tarnaka","LB Nagar");
		t.rideDetails();
		System.out.println("Fare : "+t.calculateFare());
		System.out.println();
		
		System.out.println("==== Auto ====");
		t=new AutoRide("Prem","TS59MN4792","Balanagar","Shapur Nagar");
		t.rideDetails();
		System.out.println("Fare : "+t.calculateFare());
	}

}
