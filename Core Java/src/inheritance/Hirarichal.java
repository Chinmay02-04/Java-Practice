package inheritance;

class Animal{
	Animal(){
		System.out.println("Type of a Animal");
	}
}
class Domestic extends Animal{
	Domestic(){
		System.out.println("Cow is a Domestic Animal");
	}
}
class Wild extends Animal{
	Wild(){
		System.out.println("Tiger is a Wild Animal");
	}
}


public class Hirarichal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Domestic d=new Domestic();
		System.out.println();
		Wild w=new Wild();

	}

}
