package abstraction;

public class Storage_Main {

	public static void main(String[] args) {
		Storage s;
		
		System.out.println("======= Google Drive =======");
		s=new GoogleDrive("Google Account","Chinmay",100);
		s.StorageInfo();
		s.uploadFile("Resume.pdf ");
		s.downloadFile("Receipt.pdf ");
		s.synchronize();
		System.out.println("Availabe Storage : "+s.calculateStorage(56)+" GB");
		s.backup();
		System.out.println();
		
		System.out.println("======= Drop Box =======");
		s=new DropBox("DropBox Account","Jashwanth",120);
		s.StorageInfo();
		s.uploadFile("project.pdf ");
		s.downloadFile("Abstract.pdf ");
		s.synchronize();
		System.out.println("Availabe Storage : "+s.calculateStorage(87)+" GB");
		s.backup();
		System.out.println();
		
		System.out.println("======= One Drive =======");
		s=new OneDrive("One Account","Pranavi",200);
		s.StorageInfo();
		s.uploadFile("Report.pdf ");
		s.downloadFile("Acknowledge.pdf ");
		s.synchronize();
		System.out.println("Availabe Storage : "+s.calculateStorage(75)+" GB");
		s.backup();
	}

}
