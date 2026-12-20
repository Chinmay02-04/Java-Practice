package inheritance;

class Tester extends Employee {
	private String tool;
	private String atype;
	
	public Tester(int eid, String ename, int salary,String tool,String atype) {
		super(eid,ename,salary);
		this.tool=tool;
		this.atype=atype;
	}
	@Override
	public void displayDetails() {
		System.out.println("---- Tester Details ----");
		super.displayDetails();
		System.out.println("Testing Tool : "+tool);
		System.out.println("Automation Type : "+atype);
	}
}
