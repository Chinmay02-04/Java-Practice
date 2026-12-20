package Chaining;

public class Patient {

	int patientid;
	String patientname;
	String disease;
	double bill;
	
	public Patient(int patientid) {
		this.patientid=patientid;
		System.out.println("Patient Registration Strarted");
	}
	public Patient(int patientid, String patientname) {
		this(patientid);
		this.patientname=patientname;
	}
	
	public Patient(int patientid, String patientname, String disease) {
		this(patientid,patientname);
		this.disease=disease;
	}
	public Patient(int patientid, String patientname,String disease, double bill) {
		this(patientid,patientname,disease);
		this.bill=bill;
	}
	
	public void display() {
		System.out.println("Patient ID : "+patientid);
		System.out.println("Patient Name : "+patientname);
		System.out.println("Disease : "+disease);
		System.out.println("Bill : "+bill);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Patient p=new Patient(101,"Sneha","Fever",2500);
		p.display();

	}

}
