package Constructor;
						//Parameterized Constructor
public class Employee {

	int empId;
	String empName;
	String department;
	int salary;
	
	public Employee(int id,String name,String dep, int sal) {
		empId=id;
		empName=name;
		department=dep;
		salary=sal;
	}
	
	public void display() {
		System.out.println("Employee ID : "+empId);
		System.out.println("Name : "+empName);
		System.out.println("Department : "+department);
		System.out.println("Salary : "+salary);	
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e1=new Employee(101,"Ravi","HR",35000);
		Employee e2=new Employee(102,"Priya","Developer",55000);
		Employee e3=new Employee(103,"Kiran","Testing",45000);
		
		e1.display();
		System.out.println();
		e2.display();
		System.out.println();
		e3.display();
	}

}
