package polymorphism;

public class ElectricityBillMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ElectricityBill e=new ElectricityBill();
		e.calculateBill(100);
		e.calculateBill(150,50);
		e.calculateBill(200, 100, 5);

	}

}
