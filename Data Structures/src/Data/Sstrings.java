package Data;

public class Sstrings {

	public static void main(String[] args) {
		String s="java";
		String s2=new String("developer");
		String s3=new String("java");
		System.out.println(s==s3);
		System.out.println(s.equals(s3));
		System.out.println(s.charAt(0));
		//System.out.println(s.charAt(5));
		System.out.println(s.codePointAt(1));
		System.out.println(s.codePointBefore(2));
		System.out.println(s.compareTo(s3));
		System.out.println(s.compareTo(s2));
		System.out.println(s.indexOf('v'));
		System.out.println(s.indexOf("developer"));
		System.out.println(s.indexOf("java"));
		
	}
}
