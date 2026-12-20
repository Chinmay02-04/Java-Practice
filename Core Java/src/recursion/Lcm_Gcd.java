package recursion;

public class Lcm_Gcd {
	public static int greatest(int n1,int n2,int i,int gcd ) {
		if(i>n1 || i>n2) {
			return gcd;
		}
		if(n1%i==0 && n2%i==0) {
			gcd=i;
		}
		return greatest(n1,n2,i+1,gcd);
	}
	
	//LCM
	public static int least(int n1,int n2) {
		int gcd=greatest(n1,n2,1,1);
		return (n1*n2)/gcd;
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n1=6,n2=3;
		System.out.println("The Gcd of n1 and n2 is "+greatest(n1,n2,1,1));		//GCD
		
		System.out.println("The lcm of n1 and n2 is "+least(n1,n2));		//LCM
	}

}
