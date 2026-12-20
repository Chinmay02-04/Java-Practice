package Data;

public class Employee {
	public static String Location() {
		return "Hyderabad";
	}
	public static void Company_Name() {
		System.out.println("Company is Amazon");
	}
	public void details() {
		System.out.println("Name : Chinmay");
		System.out.println("Id : 101");
		System.out.println("Salary : 20000");
	}
	public void display(String name, int id) {
		System.out.println("Emp id is "+id);
		System.out.println("Emp name is "+name);
	}
	public double AnnualSalary(int salary) {
		return salary*12;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp=new Employee();
		emp.details();
		
		System.out.println("The location of company is "+Location());
		System.out.println("Annual Salary :"+emp.AnnualSalary(20000));
		

	}

}
