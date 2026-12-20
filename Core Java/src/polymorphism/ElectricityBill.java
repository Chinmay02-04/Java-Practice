package polymorphism;

public class ElectricityBill {

	int units;
	double totbill;
	double servicecharge;
	double finalamt;
	double tax;
	
	
	public void calculateBill(int units) {
		totbill=units*8;
		System.out.println("Total Bill : "+totbill);
	}
	public void calculateBill(int units,double servicecharge) {
		calculateBill(units);
		totbill=totbill+servicecharge;
		System.out.println("Bill after service charge : "+totbill);
	}
	public void calculateBill(int units,double servicecharge,double tax) {
		
		calculateBill(units,servicecharge);
		tax=(totbill*tax)/100;
		finalamt=totbill+tax;
		System.out.println("Tax Amount : "+tax);
		System.out.println("Final Amount : "+finalamt);
		
	}
	
}
