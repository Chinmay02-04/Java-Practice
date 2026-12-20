package abstraction;

public abstract class Storage {
	String accountName;
	String userName;
	double capacity;
	
	Storage(String accountName,String userName,double capacity){
		this.accountName=accountName;
		this.userName=userName;
		this.capacity=capacity;
	}
	public void StorageInfo() {
		System.out.println("Account Name : "+ this.accountName);
		System.out.println("User Name :"+ this.userName);
		System.out.println("Capacity : "+this.capacity+ "GB");
	}
	void uploadFile(String fileName) {
		System.out.println(fileName +"Uploaded Successfully");
	}
	void downloadFile(String fileName) {
		System.out.println(fileName +"Downloaded Successfully");
	}
	abstract void synchronize();
	abstract double calculateStorage(double usedCapacity);
	abstract void backup();
}
class GoogleDrive extends Storage{
	GoogleDrive(String accountName,String userName,double capacity){
		super(accountName,userName,capacity);
	}
	void synchronize(){
		System.out.println("Google Drive Synchronize files using google sync.");
}
	double calculateStorage(double usedCapacity) {
		return this.capacity - usedCapacity;
	}
	void backup() {
		System.out.println("Google Drive backs up files to Google Cloud.");
	}
}

class DropBox extends Storage{
	DropBox(String accountName,String userName,double capacity){
		super(accountName,userName,capacity);
	}
	void synchronize(){
		System.out.println("Dropbox synchronizes files using Dropbox Sync.");
}
	double calculateStorage(double usedCapacity) {
		return this.capacity - usedCapacity;
	}
	void backup() {
		System.out.println("Dropbox backs up files using Dropbox Backup.");
	}
}

class OneDrive extends Storage{
	OneDrive(String accountName,String userName,double capacity){
		super(accountName,userName,capacity);
	}
	void synchronize(){
		System.out.println("OneDrive synchronizes files using Microsoft Sync.");
}
	double calculateStorage(double usedCapacity) {
		return this.capacity - usedCapacity;
	}
	void backup() {
		System.out.println("OneDrive backs up files to Microsoft Cloud.");
	}
}
