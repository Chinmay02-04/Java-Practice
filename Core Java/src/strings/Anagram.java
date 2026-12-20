package strings;

public class Anagram {

	public static void main(String[] args) {
		String s="anagram";
		String s2="nagaram";
		boolean flag=true;
		
		if(s.length()!=s2.length()) {
			flag=false;
		}
		else {
			char[]a=s.toCharArray();
			char[]b=s2.toCharArray();
		for(int i=0;i<a.length;i++) {
			boolean fnd=false;
			for(int j=0;j<b.length;j++) {
				if(a[i]==b[j]) {
					b[j]='0';
					fnd=true;
					break;
				}
				
			}
			if(!fnd) {
				flag=false;
				break;
				
			}
		}
		
	}
	System.out.println(flag);
	}

}






