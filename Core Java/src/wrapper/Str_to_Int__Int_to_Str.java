package wrapper;

public class Str_to_Int__Int_to_Str {

	public static void main(String[] args) {
		
		//STRING TO INTEGER
		String s="100";
		Integer i=Integer.valueOf(s);
		System.out.println(i);
		
//		String str="100abc";
//		Integer j=Integer.valueOf(str);
//		//System.out.println(j);    gets error because ValueOf works for only converting integer if it has chars not possible
		
		//INTEGER TO STRING
		Integer in=30;
		String s1=in.toString();
		String s2=String.valueOf(in);
		System.out.println(s1);
		System.out.println(s2);

	}

}
