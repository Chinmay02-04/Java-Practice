package strings;
import java.util.*;
public class Countchar {

	public static void main(String[] args) {
		String s="javaEEdeve";
		int cnt=0;
		char []ss=s.toCharArray();
		for(int i=0;i<s.length();i++) {
			if(ss[i]=='e'||ss[i]=='E') {
				System.out.println(ss[i]);
				cnt++;
			}
			
		}
		System.out.println(cnt);

	}

}
