package Data;

interface Print{
	void printing();
}
interface Scan{
	void Scanning();
}
interface Fax{
	void sendMsg();
}

public class Smartmachine implements Print,Scan,Fax {
	@Override
	public void sendMsg() {
		System.out.println("Fax Message");
	}
	@Override
	public void Scanning() {
		System.out.println("Scanning the document");
		
	}
	@Override
	public void printing() {
		System.out.println("Printing the document");
	}
	
	
	public static void main(String[] args) {
		Smartmachine s=new Smartmachine();
		s.sendMsg();
		s.Scanning();
		s.printing();
	}
}
