package Data;

public class employeee_main {

	public static void main(String[] args) {
		Employeee e=new developer(1,"Chinmay",500000);
		System.out.println("===== Developer =====");
		e.display();
		e.work();
		System.out.println();
		
		System.out.println("===== Tester =====");
		Employeee e1=new tester(2,"Shinu",70000);
		e1.display();
		e1.work();
		System.out.println();
		
		System.out.println("===== Manager =====");
		Employeee e2=new manager(3,"Jashu",780000);
		e2.display();
		e2.work();
	}

}
