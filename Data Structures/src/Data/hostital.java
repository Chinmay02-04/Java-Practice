package Data;

abstract class hospital {
	int pid;
	String pname;
	String disease;
	final int admin_fee=500;
	
	public hospital(int pid,String pname,String disease) {
		this.pid=pid;
		this.pname=pname;
		this.disease=disease;
	}
	public void display() {
		System.out.println("Patient Id : "+pid);
		System.out.println("Patient Name : "+pname);
		System.out.println("Patient disease : "+disease);
		//System.out.println("Total Fee : "+tot);
	}
	public int fee(int scan,int admin_fee) {
		int tot=scan+admin_fee;
		return tot;
	}
}


