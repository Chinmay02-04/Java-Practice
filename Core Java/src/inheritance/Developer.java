package inheritance;

class Developer extends Employee {
	private String progl;
	private String projname;
	
	public Developer(int eid, String ename,int salary, String progl,String projname) {
		super(eid,ename,salary);
		this.progl=progl;
		this.projname=projname;
	}
	
	@Override
	public void displayDetails() {
		System.out.println("---- Developer Details ----");
		super.displayDetails();
		System.out.println("Programming language : "+progl);
		System.out.println("Project Name : "+projname);
	}
}
