package inheritance;

class Doctor {
	private int doctorid;
	private String doctorName;
	private String specialization;
	
	public Doctor(int doctorid, String doctorName, String specialization) {
		this.doctorid=doctorid;
		this.doctorName=doctorName;
		this.specialization=specialization;
	}
	
	public int getid(int doctorid) {
		return doctorid;
	}
	
	public String getname(String doctorName) {
		return doctorName;
	}
	
	public String getName(String specialization) {
		return specialization;
	}
	
	public void setid(int doctorid) {
		this.doctorid=doctorid;
	}
	
	public void setname(String doctorName) {
		this.doctorName=doctorName;
	}
	
	public void setspec(String specialization) {
		this.specialization=specialization;
	}
	
	public void displayDetails() {
		System.out.println("Doctor ID : "+doctorid);
		System.out.println("Doctor Name : "+doctorName);
		System.out.println("Specialization : "+specialization);
	}
}

