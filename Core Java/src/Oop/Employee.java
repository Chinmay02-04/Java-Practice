package Oop;

public class Employee {
	static String companyName="ABC Technologies";
	static {
		System.out.println("Company Information Loaded");
	}
	{
		System.out.println("Employee Object Created");
	}
	int empId;
	String empName;
	int salary;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println();
		Employee emp1=new Employee();
		Employee emp2=new Employee();
		Employee emp3=new Employee();
		System.out.println();
		System.out.println("Company : "+companyName);
		
		System.out.println("\nEmployee 1");
		emp1.empId=101;
		emp1.empName="Rahul";
		emp1.salary=45000;
		System.out.println("ID : "+emp1.empId+"\nName : "+emp1.empName+"\nSalary : "+emp1.salary);
		
		System.out.println("\nEmployee 2");
		emp2.empId=102;
		emp2.empName="Sneha";
		emp2.salary=52000;
		System.out.println("ID : "+emp2.empId+"\nName : "+emp2.empName+"\nSalary : "+emp2.salary);
		
		System.out.println("\nEmployee 3");
		emp3.empId=103;
		emp3.empName="Arjun";
		emp3.salary=60000;
		System.out.println("ID : "+emp3.empId+"\nName : "+emp3.empName+"\nSalary : "+emp3.salary);

	}

}
