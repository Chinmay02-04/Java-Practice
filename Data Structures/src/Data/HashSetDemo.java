package Data;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		//HashSet<Integer>hs=new HashSet();
		LinkedHashSet<Integer> hs=new LinkedHashSet();
		hs.add(-3);
		hs.add(4);
		for(int i=0;i<=10;i++) {
			hs.add(i);
		}
		hs.add(6);
		hs.add(-2);
		hs.add(-7);
		hs.add(5);
		hs.add(0);
		System.out.println(hs);
		System.out.println("Size : "+hs.size());
		System.out.println(hs.remove(6));
		System.out.println("Size after removing : "+hs.size());
		System.out.println(hs);
		
	}

}
