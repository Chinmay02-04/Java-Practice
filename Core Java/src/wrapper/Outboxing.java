package wrapper;

public class Outboxing {
	public static void main(String[] args) {
		Integer a=10;
		int b=a;
		int c=a.intValue();
		System.out.println(a==b);
		System.out.println(a==c);
		}
}
