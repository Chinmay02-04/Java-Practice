package interfaces;

public class Storage_Main {

	public static void main(String[] args) {
		Storage s=new AWS_S3();
		System.out.println("===== AWS S3 =====");
		s.upload("Resume.pdf");
		s.download("Receipt.pdf");
		s.delete("doc.pdf");
		System.out.println();
		
		System.out.println("===== Google Cloud Storage =====");
		Storage s1=new Google_Cloud_Storage();
		s1.upload("Test.pdf");
		s1.download("Assignment.pdf");
		s1.delete("notes.pdf");
		System.out.println();
		
		System.out.println("===== Azure Blob Storage =====");
		Storage s2=new Azure();
		s2.upload("Ack.pdf");
		s2.download("hall.pdf");
		s2.delete("work.pdf");
	}

}
