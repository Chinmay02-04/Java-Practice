package Statements;
import java.util.Scanner;
public class College {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Entrance Exam Rank ");
		int rank=sc.nextInt();
		System.out.println("Enter Intermediate Percantage ");
		int per=sc.nextInt();
		System.out.println("Enter Age");
		int age=sc.nextInt();
		if(rank<=1000 && per>=75 ) {
			if(age>=17) {
			System.out.println("Admission Confirmed");
		}
			else {
				System.out.println("Admission not confirmed");
			}
		}
		else {
			System.out.println("Not Eligible: Rank or Percentage criteria not satisfied");
		}
		sc.close();
	}

}
