package Constructor;

public class Mobile {
	int mobileid;
	String brand;
	String model;
	double price;
	

	public Mobile() {			//Default Constructor
		mobileid=1001;
		brand="Samsung";
		model="Galaxy A35";
		price=28000.0;
	}

	public Mobile(int m,String b,String ml,double p) {			//Parameterized Constructor
		mobileid=m;
		brand=b;
		model=ml;
		price=p;
	}
	

	public Mobile(Mobile m2) {				//Copy Constructor
		mobileid=m2.mobileid;
		brand=m2.brand;
		model=m2.model;
		price=m2.price;			//we can change values like price 23000.0 then change will be in m3 only, not in m2.
	}


	public void display() {
		System.out.println("Mobile ID : "+mobileid);
		System.out.println("Brand : "+brand);
		System.out.println("Model : "+model);
		System.out.println("Price :"+price);
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Mobile m1=new Mobile();
		Mobile m2=new Mobile(1002,"OnePlus","Nord CE 5",24999.0);
		Mobile m3=new Mobile(m2);
		
		System.out.println("Mobile 1 (Default Constructor)");
		m1.display();
		System.out.println();
		
		System.out.println("Mobile 2 (Parameterized Constructor)");
		m2.display();
		System.out.println();
		
		System.out.println("Mobile 3 (Copy Constructor)");
		m3.display();
		System.out.println();
		
		System.out.println("After Updation");
		System.out.println();
		
		m3.price=23000.0;			//for updating the m3 price and see the changes in m2 and m3.
		
		
		System.out.println("Mobile 2 (Parameterized Constructor)");
		m2.display();
		System.out.println();
		
		System.out.println("Mobile 3 (Copy Constructor)");
		m3.display();
		

	}

}
