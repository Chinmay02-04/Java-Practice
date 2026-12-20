package strings;

public class RemoveSpace {

	public static void main(String[] args) {

		String s="Java Development";
		System.out.println(s.replace(" ",""));		
		String s1="JaVa DeVELOpmenT";
		System.out.println(s1.replaceAll("[A-Z]", ""));
		System.out.println(s1.replaceAll("[a-z]", ""));
		String s2="Java2 568Development1312";
		System.out.println(s2.replaceAll("[0-9]",""));
	}

}
