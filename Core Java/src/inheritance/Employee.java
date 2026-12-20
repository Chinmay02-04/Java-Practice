package inheritance;

class Employee {
	private int eid;
	private String ename;
	private int salary;
	
	public Employee(int eid, String ename, int salary) {
		this.eid=eid;
		this.ename=ename;
		this.salary=salary;
	}
	public int getid(int eid) {
		return eid;
	}
	public String getname(String ename) {
		return ename;
	}
	public int getsalary(int salary) {
		return salary;
	}
	
	public void setid(int eid) {
		this.eid=eid;
	}
	public void setname(String ename) {
		this.ename=ename;
	}
	public void setsalary(int salary) {
		this.salary=salary;
	}
	
	public void displayDetails() {
		System.out.println("Employee ID : "+eid);
		System.out.println("Employee Name : "+ename);
		System.out.println("EMployee Salary : "+salary);
	}
}
