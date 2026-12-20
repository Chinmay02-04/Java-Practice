package strings;

public class CntCharFreq {

	public static void main(String[] args) {
		String s="javadev";
		s=s.toUpperCase();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(s.indexOf(ch)==i) {
				int cnt=0;
				for(int j=0;j<s.length();j++) {
					if(s.charAt(j)==ch) {
						cnt++;
					}
				}
				System.out.println(ch+" - "+cnt);
			}
		}

	}

}
