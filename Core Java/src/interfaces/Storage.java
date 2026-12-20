package interfaces;

public interface Storage {
	void upload(String filename);
	void download(String filename);
	void delete(String filename);
}
class AWS_S3 implements Storage{
	public void upload(String filename){
		System.out.println(filename+" - uploaded to AWS S3");
	}
	public void download(String filename){
		System.out.println(filename+" - downloaded from AWS S3");
	}
	public void delete(String filename){
		System.out.println(filename+" - deleted from AWS S3");
	}
}
class Google_Cloud_Storage implements Storage{
	public void upload(String filename) {
		System.out.println(filename+" - uploaded to Google Cloud Storage");
	}
	public void download(String filename){
		System.out.println(filename+" - downloaded from Google Cloud Storage");
	}
	public void delete(String filename){
		System.out.println(filename+" - deleted from Google Cloud Storage");
	}
}
class Azure implements Storage{
	public void upload(String filename) {
		System.out.println(filename+" - uploaded to Azure");
	}
	public void download(String filename){
		System.out.println(filename+" - downloaded from Azure");
	}
	public void delete(String filename){
		System.out.println(filename+" - deleted from Azure");
	}
}
