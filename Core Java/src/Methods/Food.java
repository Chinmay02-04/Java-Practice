package Methods;

import java.util.Scanner;

public class Food {
	double bill;
	double discount;
	double finalbill;
	
	public void displayMenu() {
		System.out.println("=====FOOD MENU=====");
		System.out.println("1. Pizza		-Rs. 250");
		System.out.println("2. Burger		-Rs. 150");
		System.out.println("3. Biryani		-Rs. 300");
		System.out.println("4. Sandwich		-Rs. 120");
		System.out.println("5. Pasta		-Rs. 200");
	}
	
	public double calculateBill(int quantity,double price) {
		double bill=quantity * price;
		System.out.println("Total Bill : "+bill);
		return bill;
	}
	
	public double calculateDiscount(double bill) {
		if(bill>1000) {
		discount=bill*0.10;
		}
		else {
			discount=0;
		}
		finalbill=bill-discount;
		return discount;
	}
	
	public void printBill() {
		System.out.println("=====FINAL BILL=====");
		System.out.println("Total Bill : Rs. "+bill);
		System.out.println("Discount : Rs. "+discount);
		System.out.println("FinalAmount : Rs. "+finalbill);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Food f=new Food();
		f.displayMenu();
		System.out.println("Enter your choice : ");
		int choice=sc.nextInt();
		System.out.println("Enter quantity : ");
		int quantity=sc.nextInt();
		
		double price=0;
		
		switch(choice) {
		case 1 :
			price=250;
			break;
		case 2:
			price=150;
			break;
		case 3:
			price=300;
			break;
		case 4 :
			price=120;
			break;
		case 5 :
			price=200;
			break;
		default:
			System.out.println("Invalid Choice");
			sc.close();
			return;
		}
		
		double total=f.calculateBill(quantity,price);
		f.calculateDiscount(total);
		f.printBill();
		sc.close();

	}

}
