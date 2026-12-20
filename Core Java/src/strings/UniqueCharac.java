package strings;

public class UniqueCharac {
	
	public static void unique() {
		String s="javajavajavadevdevdev";
		String w="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(w.indexOf(ch)==-1) {
				w+=ch;
			}
		}
		System.out.println(w);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		unique();

	}

}
