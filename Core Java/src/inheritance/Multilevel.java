package inheritance;

class GrandParent{
	GrandParent()
	{
		System.out.println("GrandFather earned a propery that costs 70 lakhs and house in village");
	}
}
class Parent extends GrandParent{
	Parent(){
		System.out.println("Apart from GrandFather, Father earned a propery that costs 90 lakhs and house in city");
	}
}

class Child extends Parent{
	Child(){
		System.out.println("All the Propery earned by GrandParent and parent goes to child");
	}
}

public class Multilevel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c=new Child();

	}

}
