package inheritance;

class Surgeon extends Doctor{
	private String surgeonType;
	private int yoe;
	
	public Surgeon(int doctorid,String doctorName,String specialization,String surgeonType, int yoe){
		super(doctorid,doctorName,specialization);
		this.surgeonType=surgeonType;
		this.yoe=yoe;
	}
	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Surgeon Type : "+surgeonType);
		System.out.println("Year of Experience : "+yoe+" years");
	}

}
