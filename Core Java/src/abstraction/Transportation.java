package abstraction;

public abstract class Transportation {
	String driverName;
	String vehicleNo;
	String pickupLoc;
	String dropLoc;
	
	Transportation(String driverName,String vehicleNo,String pickupLoc,String dropLoc){
		this.driverName=driverName;
		this.vehicleNo=vehicleNo;
		this.pickupLoc=pickupLoc;
		this.dropLoc=dropLoc;
	}
	public void rideDetails() {
		System.out.println("Driver Name : "+driverName);
		System.out.println("Vehicle Nimber : "+vehicleNo);
		System.out.println("Pickup Location : "+pickupLoc);
		System.out.println("Drop Location : "+dropLoc);
	}
	abstract double calculateFare();
}

class BikeRide extends Transportation{
	BikeRide(String driverName,String vehicleNo,String pickupLoc,String dropLoc){
		super(driverName,vehicleNo,pickupLoc,dropLoc);
	}
	@Override
	double calculateFare() {
		return 10*5;
	}
}

class CarRide extends Transportation{
	CarRide(String driverName,String vehicleNo,String pickupLoc,String dropLoc){
		super(driverName,vehicleNo,pickupLoc,dropLoc);
	}
	@Override
	double calculateFare() {
		return 10*15;
	}
}

class AutoRide extends Transportation{
	AutoRide(String driverName,String vehicleNo,String pickupLoc,String dropLoc){
		super(driverName,vehicleNo,pickupLoc,dropLoc);
	}
	@Override
	double calculateFare() {
		return 10*8;
	}
}
