package encaptulation;
import java.util.Scanner;
public class OttMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Ott o=new Ott();
		int id=sc.nextInt();
		sc.nextLine();
		String name=sc.nextLine();
		String email=sc.nextLine();
		String plan=sc.nextLine();
		String date=sc.nextLine();
		
		o.setid(id);
		o.setname(name);
		o.setemail(email);
		o.setplan(plan);
		o.setexp(date);
		
		System.out.println("======= Subsciber Details =======");
		System.out.println("Subscriber Id : "+o.getid());
		System.out.println("Name : "+o.getname());
		System.out.println("Email : "+o.getemail());
		System.out.println("Subscription Plan : "+o.getplan());
		System.out.println("Subscription Expiry Date : "+o.getexp());
	}

}
