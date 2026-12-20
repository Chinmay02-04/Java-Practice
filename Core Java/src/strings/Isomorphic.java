package strings;
import java.util.*;
public class Isomorphic {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String t=sc.nextLine();
		boolean f=true;
		if(s.length()!=t.length()){
			f=false;
		}
		else {
			for(int i=0;i<s.length();i++) {
				if(s.indexOf(s.charAt(i))!=t.indexOf(t.charAt(i))) {
					f=false;
				}
			}
		}
		System.out.println(f);
	}

}
