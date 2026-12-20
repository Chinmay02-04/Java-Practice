package strings;

public class LongestWord {

	public static void main(String[] args) {
		String s="I am a Java Developer";
		String w[]=s.split(" ");
		String longest="";
		for(int i=0;i<w.length;i++) {
			if(w[i].length()>longest.length()) {
				longest=w[i];
			}
		}
		System.out.println(longest);
	}

}
