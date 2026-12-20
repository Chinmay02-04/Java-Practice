package WeekDays;
import java.util.Scanner;
public class Menu {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("==== MENU ====");
		System.out.println("1.Pizza \n2.Burger \n3.Sandwich \n4.Biryani \n5.Coffee");
		System.out.print("Enter your choice : ");
		int choice=sc.nextInt();
		switch(choice) {
		case 1: 
			System.out.println("Pizza \nPrize = ₹120");
			break;
		case 2: 
			System.out.println("Burger \nPrize = ₹150");
			break;
		case 3: 
			System.out.println("Sandwich \nPrize = ₹110");
			break;
		case 4: 
			System.out.println("Biryani \nPrize = ₹430");
			break;
		case 5: 
			System.out.println("Coffee \nPrize = ₹80");
			break;
		default: 
			System.out.println("Item Not Available");
		}
	}

}
