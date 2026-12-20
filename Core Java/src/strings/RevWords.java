package strings;

public class RevWords {
	
	public static void ReverseWords() {
		String s="I Love Java";
		String []w=s.split(" ");
		for(int i=w.length-1;i>=0;i--) {
			System.out.print(w[i]+" ");
		}
	}

	public static void main(String[] args) {
		ReverseWords();
	}

}
