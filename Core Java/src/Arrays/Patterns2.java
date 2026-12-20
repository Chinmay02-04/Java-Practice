package Arrays;

public class Patterns2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		
		System.out.println();// for space between 2 program outputs
		//other problem
		
		for(int i=4;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		
		
		//other problem(right side)
		
		System.out.println();// for space between 2 program outputs
		
		for(int i=1;i<=4;i++) {
			for(int j=2;j<=i;j++) {		//space
				System.out.print(" ");
			}
					for(int k=4;k>=i;k--) {
				System.out.print("*");			//if we keep space after * we get down pyramid
			}
					System.out.println();
		}
		
		
		System.out.println();// for space between 2 program outputs
		
		
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4-i;j++) {		//space
				System.out.print(" ");
			}
					for(int k=1;k<=i;k++) {
				System.out.print("*");			//if we keep space after * we get up pyramid
			}
					System.out.println();
		}
		
		
		System.out.println();// for space between 2 program outputs
		
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4-i;j++) {		//space
				System.out.print(" ");
			}
					for(int k=1;k<=i;k++) {
				System.out.print(i);			
			}
					System.out.println();
		}
		
		System.out.println();// for space between 2 program outputs
		
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
		System.out.println();// for space between 2 program outputs
		
		for(int i=4;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
		
			System.out.println();// for space between 2 program outputs
		
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
		
		
			System.out.println();// for space between 2 program outputs
		
		for(int i=4;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
		
	}

}
