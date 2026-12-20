package Methods;
import java.util.Scanner;
import java.util.Random;

public class RPS {
	static int cs;
	static int us;
	static int tie;
	static Scanner sc=new Scanner(System.in);
	
	public static void gameStart() {
		
		Random rd=new Random();
		String arr[]= {"Rock","Scissor","Paper"};
		
		//USER INPUT
		
		System.out.println("Enter User Input : ");
		int usi=sc.nextInt();
		
		while(usi<0 || usi>2) {
			System.out.println("Invalid User Input, Please enter valid input from o to 2");
			usi=sc.nextInt();
		}
		String usc=arr[usi];
		System.out.println("User Input : "+usc);
		
		//COMPUTER INPUT
		int cmi=rd.nextInt(3);
		String cmc=arr[cmi];
		System.out.println("Computer Choice : "+cmc);
		
		//GAME LOGIC
		if(usc.equals(cmc)) {
			System.out.println("Game is Tie");
			tie++;
		}
		else if(usc.equals("s")&&cmc.equals("p") || usc.equals("r")&&cmc.equals("s") || usc.equals("p")&&cmc.equals("r")) {
			System.out.println("User Win");
			us++;
		}
		else {
			System.out.println("Computer Win");
			cs++;
		}
	}
	
	public static void score() {
		System.out.println("Computer Score : "+cs);
		System.out.println("User Score : "+us);
		System.out.println("Tie Score : "+tie);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("1. Game Start \n2. Game Score \n3. Exit");
		
		boolean start=true;
		while(start) {
			System.out.println("Enter the Choice : ");
			int ch=sc.nextInt();
		switch(ch) {
		case 1:
			gameStart();
			break;
		case 2:
			score();
			break;
		case 3:
			System.out.println("Come Again and Play");
			start=false;
			break;
		default :
			System.out.println("Invalid choice , please choose valid choice");
		}
		}
		
	}

}
