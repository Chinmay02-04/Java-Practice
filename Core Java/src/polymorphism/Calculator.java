package polymorphism;


public class Calculator {
	int a;
	int b;
	
	public Calculator() {
		System.out.println("Calculator Start");
	}
	public Calculator(int a,int b) {
		System.out.println(" parameters Constructor ");
		this.a=a;
		this.b=b;
	}
	public void add(int a, int b) {
		System.out.println("2 parameter");
		System.out.println(a+b);
	}
	public void add(int a ,int b,int c) {
		System.out.println("3 parameter");
		System.out.println(a+b+c);
	}
	public void add(int a,double b) {
		System.out.println("double type method");
		System.out.println(a+b);
	}
}
