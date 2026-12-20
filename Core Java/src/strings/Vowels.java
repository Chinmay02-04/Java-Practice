package strings;

public class Vowels {

	public static void main(String[] args) {
		String s="javadev";
		int cnt=0;
		char[]ss=s.toCharArray();
		for(int i=0;i<s.length();i++) {
			if(ss[i]=='a'||ss[i]=='e'||ss[i]=='i'||ss[i]=='o'||ss[i]=='u') {
				System.out.print(ss[i]+" ");
				cnt++;
			}
		}
		System.out.println();
		System.out.println("No of Vowels:" +cnt);

	}

}
