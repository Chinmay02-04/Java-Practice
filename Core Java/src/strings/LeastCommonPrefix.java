package strings;
import java.util.*;
public class LeastCommonPrefix {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		String[]s=new String[n];
		for(int i=0;i<n;i++) {
			s[i]=sc.next();
		}
		String p=s[0];
		for(int i=1;i<s.length;i++) {
			while(!s[i].startsWith(p)) {
				p=p.substring(0,p.length()-1);
				if(p.isEmpty()) {
					break;
				}
			}
		}
		System.out.println(p);
		

	}

}
