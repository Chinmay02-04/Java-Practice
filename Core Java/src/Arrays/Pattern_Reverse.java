package Arrays;
public class Pattern_Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=4;i>=1;i--) {
			for(int j=1;j<=4;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}

		// OTHER Problem
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4;j++) {
				if(i==j) {
					System.out.print("* ");
				}
				else {
					System.out.print("- ");
				}
			}
			System.out.println();
		}
		
		// Other Problem
		
		for(int i=1;i<=5;i++) {					//try by taking n value 
			for(int j=1;j<=5;j++) {
				if(i==j ||i+j==6) {
					System.out.print("* ");
				}
				else {
					System.out.print("- ");
				}
			}
			System.out.println();
		}
		
		
		// OTHER PROBLEM
		
		
		
		
	}

}
