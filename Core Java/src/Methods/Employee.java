package Methods;

public class Employee {

	int eid;
	String ename;
	double esalary;
	double annualsal;
	
	public Employee(int eid,String ename,double esalary) {
		this.eid=eid;
		this.ename=ename;
		this.esalary=esalary;
	}
	
	public static void displayCompanyName() {
		System.out.println("Company : Microsoft");
	}
	
	public void calculateAnnualSalary() {
		annualsal=esalary*12;
	}
	
	public void display() {
		calculateAnnualSalary();
		displayCompanyName();
		System.out.println("Employee ID : "+eid);
		System.out.println("Employee Name : "+ename);
		System.out.println("Employee Monthly Salary : "+esalary);
		System.out.println("Employee Annual Salary : "+annualsal);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e1=new Employee(1,"Chinmay",40000);
		Employee e2=new Employee(2,"Shinu",50000);
		Employee e3=new Employee(3,"Jashu",80000);
		
		e1.display();
		System.out.println("=================================");
		e2.display();
		System.out.println("=================================");
		e3.display();
		

	}

}
