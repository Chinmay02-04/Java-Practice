package strings;

public class Palindrome {

	public static void main(String[] args) {
		String s="madam";
		//String o=s;
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
		}
		if(rev.equals(s)) {
			System.out.println(s+" palindrome");
		}
		else {
			System.out.println(s+" Not Palindrome");
		}

	}

}
