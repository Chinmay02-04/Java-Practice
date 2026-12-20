package Data;

abstract class Employeee {
	int empid;
	String ename;
	int empsal;
	
	public Employeee(int empid,String ename, int empsal) {
		this.empid=empid;
		this.ename=ename;
		this.empsal=empsal;
	}
	public void display() {
		System.out.println("Employee ID : "+empid);
		System.out.println("Employee name : "+ename);
		System.out.println("Employee Salary : "+empsal);
	}
	abstract void work();
}

class developer extends Employeee{
	developer(int empid,String ename,int empsal){
		super(empid,ename,empsal);
	}
	@Override
	public void work() {
		System.out.println("Writing code....");
	}
}
class tester extends Employeee{
	tester(int empid,String ename,int empsal){
		super(empid,ename,empsal);
	}
	@Override
	public void work() {
		System.out.println("Testing code....");
	}
}
class manager extends Employeee{
	manager(int empid,String ename,int empsal){
		super(empid,ename,empsal);
	}
	@Override
	public void work() {
		System.out.println("Manages the work....");
	}
}