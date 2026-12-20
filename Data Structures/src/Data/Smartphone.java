package Data;

interface camera{
	void click();
}
interface gallery{
	void watch();
}
interface maps{
	void location();
}
interface whats{
	void msg();
}
interface google{
	void search();
}
interface instagram{
	void reels();
}


public class Smartphone implements camera,gallery,maps,whats,google,instagram {
	

	@Override
	public void reels() {
		System.out.println("Instagram is to connect to peaople and post the reels");
		
	}

	@Override
	public void search() {
		System.out.println("The Data which is unknown can search in google");
		
	}

	@Override
	public void msg() {
		System.out.println("Whatsapp are used to communicate with the people");
		
	}

	@Override
	public void location() {
		System.out.println("Maps are used to see the unknown location details");
		
	}

	@Override
	public void watch() {
		System.out.println("The photos taken through camera can see here");
		
	}

	@Override
	public void click() {
		System.out.println("Photos are taken through camera");
		
	}

	public static void main(String[] args) {
		Smartphone s=new Smartphone();
		s.click();
		s.watch();
		s.location();
		s.msg();
		s.search();
		s.reels();
	}

}
