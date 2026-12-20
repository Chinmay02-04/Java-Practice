package encaptulation;

import java.util.Scanner;

public class LibraryMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Library l=new Library();
		int bookid=sc.nextInt();
		int overduedays=sc.nextInt();
		int days2=sc.nextInt();
		int dummy=sc.nextInt();
		int days3=sc.nextInt();
		
		l.setid(bookid);
		l.setdue(overduedays);
		
		System.out.println(l.fineBydays(days2));
		System.out.println(l.fixed());
		System.out.println(l.fixedbydays_fixed(days3));
		System.out.println(l.getid());
		System.out.println(l.getdue());

	}

}
