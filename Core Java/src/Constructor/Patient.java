package Constructor;

public class Patient {
	
	int patientid;
	String patientname;
	String disease;
	double bill;
	
	public Patient() {
		this(101,"Rahul","Fever",2500);
	}
	
	public Patient(int patientid, String patientname,String disease,double bill) {
		this.patientid=patientid;
		this.patientname=patientname;
		this.disease=disease;
		this.bill=bill;
		System.out.println("Patient Registration Started");
	}
	public void display() {
		System.out.println("Patient Id : "+patientid);
		System.out.println("Patient Name : "+patientname);
		System.out.println("Disease : "+disease);
		System.out.println("Bill Amount : "+bill);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Patient p=new Patient(101,"Rahul","Fever",2500);
		p.display();

	}

}
