package strings;

import java.util.Arrays;

public class Anagramusingmethods {
	
	public static void anagram() {
		String s="anagram";
		String s1="nagaram";
		
		char[]a=s.toCharArray();
		char[]b=s1.toCharArray();
		
		Arrays.sort(a);
		Arrays.sort(b);
		
		if(Arrays.equals(a, b)) {
			System.out.println(true);
		}
		else {
			System.out.println(false);
		}
	}

	public static void main(String[] args) {
		anagram();
	}

}
