package Arrays;
import java.util.Random;
import java.util.Scanner;
public class Random_Class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] a= {"r","s","p"};
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter user choice 0 to 2 : ");
		int us=sc.nextInt();
		while(us<0 || us>=3) {
			System.out.println("Invalid Choice, Enter valid Choice");
			us=sc.nextInt();
		}
		String uc=a[us];
		System.out.println("user choice "+uc);
		
		Random rm=new Random();
		System.out.println("---- Computer Choice ------");
		int com_ch=rm.nextInt(3);
		String comch=a[com_ch];
		System.out.println("Computer choice : "+comch);
		
		if(uc.equals("r")&&comch.equals("s") || uc.equals("p")&&comch.equals("r") || uc.equals("s")&&comch.equals("p") ) {
			System.out.println("User win");
		}
		else if(uc.equals(comch)) {
			System.out.println("Game Tie");
		}
		else {
			System.out.println("Computer Win");
		}
		
	}

}
