package inheritance;

class Fruits{
	Fruits(){
		System.out.println("This is a Fruit");
	}
}
class Dryfruits extends Fruits{
	Dryfruits(){
		System.out.println("This a dry fruit");
	}
}
class Walnut extends Dryfruits{
	Walnut(){
		System.out.println("Walnut is a dryfruit");
	}
}
class Freshfruit extends Fruits{
	Freshfruit(){
		System.out.println("This is a fresh fruit");
	}
}
class Grape extends Freshfruit{
	Grape(){
		System.out.println("Grape is a fresh fruit");
	}
}


public class Hybrid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Walnut w=new Walnut();
		System.out.println();
		Grape g=new Grape();

	}

}
