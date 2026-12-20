package Oop;

public class Mobile {
	static String brand="Samsung";
		// TODO Auto-generated method stub
		static {
			
			System.out.println("Mobile Store Opened");
		}
		
		{
			System.out.println("Mobile Object Created");
		}
		
		String model;
		int price;
		String color;
		
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			System.out.println();
			Mobile m=new Mobile();
			Mobile m1=new Mobile();
			
			System.out.println("\nBrand : "+brand);
			
			System.out.println("\nMobile 1");
			m.model="Galaxy A55";
			m.price=35000;
			m.color="Black";
			System.out.println("Model : "+m.model+"\nPrice : "+m.price+"\nColor : "+m.color);
			
			System.out.println("\nMobile 2");
			m1.model="Galaxy S24";
			m1.price=75000;
			m1.color="Blue";
			System.out.println("Model : "+m1.model+"\nPrice : "+m1.price+"\nColor : "+m1.color);
			
			

		}
		
		

	}

