package recursion;

public class Numbers {

	public static void numbers(int n) {
		if(n>5) {
			return;
		}
		System.out.println(n);
		numbers(n+1);
	}
	
	//sum from 1 to 5
	public static int add(int n,int sum) {
		if(n>5) {
			return sum;
		}
		sum=sum+n;
		return add(n+1,sum);
	}
	
	
	//Factorial of a number
	public static int fact(int n,int res) {
		if(n==0) {
			return res;
		}
		res=res*n;
		return fact(n-1,res);
	}
	
	//Sum of digits
	public static int sumd(int n,int sum) {
		if(n<=0) {
			return sum;
		}
		return sumd(n/10 , sum+n%10);
	}
	
	//Reverse of a Number
	public static int reverse(int n,int rev) {
		if(n<=0) {
			return rev;
		}
		return reverse(n/10 , (rev*10)+(n%10));
	}
	
	//Prime or Not
	public static boolean prime(int n,int i) {
		if(n<=1) {
			return false;
		}
		if(n==i) {
			return true;
		}
		if(n%i==0) {
			return false;
		}
		return prime(n,i+1);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	numbers(1);	
	
	int res = add(1,0);			//SUM
	System.out.println("Sum : "+res);
	
	System.out.println("Factorial of "+5+ " is "+fact(5,1));		//FACTORIAL
	
	System.out.println("Sum of digits : "+sumd(123,0));			//SUM OF DIGITS
	
	System.out.println("Reverse of a number : "+reverse(4567,0));		//REVERSE 
	
	System.out.println(prime(11,2));			//PRIME OR NOT i starts from 2
	
	
	
	}

}
