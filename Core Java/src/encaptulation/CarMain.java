package encaptulation;
import java.util.Scanner;
public class CarMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter input ");
		int n=sc.nextInt();
		sc.nextLine();
		for(int i=1;i<=n;i++) {
		
		Car c1=new Car();
		String model=sc.nextLine();
		int year=sc.nextInt();
		sc.nextLine();
		
		c1.setmodel(model);
		c1.setyear(year);
		System.out.println("\nMode1 : "+c1.getmodel()+"\nYear : "+c1.getyear());
		System.out.println();
		}
		sc.close();
	}

}
