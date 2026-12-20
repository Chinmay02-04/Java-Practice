package strings;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		String s1="java";
		String s2=new String("Programming");
		String s3=new String("java");
		String s4="Java";
		String s5="Chinmay2004";
		System.out.println(s1.length());
		
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		
		System.out.println(s1.equalsIgnoreCase(s4));
		
		System.out.println(s1.charAt(2));
		
		System.out.println(s1.indexOf('v'));
		
		System.out.println(s1.concat(" language"));
		System.out.println(s3.concat(" Advance"));
		
		System.out.println(s1.toUpperCase());
		System.out.println(s3.toLowerCase());
		
		System.out.println(s4.replace('a', 'x'));
		
		System.out.println(s5.replaceAll("[0-9]", "B"));
		
		System.out.println(s5.replaceAll("[A-Z]", "a"));
		System.out.println(s5.replaceAll("[a-z]", "A"));
		
		String s=" Java Programming ";
		System.out.println(s.trim());
		String ss=" Java is a\u2003programming language ";
		System.out.println(ss.strip());
		
		System.out.println(s.toCharArray());
		
		
		System.out.println(s1.startsWith("j"));
		System.out.println(s1.startsWith("y"));
		
		System.out.println(s1.endsWith("a"));
		System.out.println(s1.endsWith("s"));
		
		System.out.println(s.isEmpty());
		
		System.out.println(s1.compareTo(s4));
		String sss="java";
		System.out.println(s1.compareTo(sss));
		System.out.println(s4.compareTo(s1));
		System.out.println(s1.compareTo(s4));
		
		System.out.println(s1==s3.intern());
		System.out.println(s.split("a"));
		
		System.out.println(Arrays.toString(s.split("a")));
		
		System.out.println(sss.contains("java"));
		System.out.println(s2.substring(3,7));
		
	}

}
