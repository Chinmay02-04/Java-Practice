package inheritance;

public class Maaiin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Developer d=new Developer(201,"Anjali",65000,"Java","Online Banking System");
		Tester t=new Tester(202,"Kiran",55000,"Selenium","Hybrid Framework");
		d.displayDetails();
		t.displayDetails();

	}

}
