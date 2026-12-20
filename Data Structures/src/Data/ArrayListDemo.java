package Data;

import java.util.ArrayList;
import java.util.HashSet;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList<Integer>al=new ArrayList();
		al.add(10);
		al.add(11);
		al.add(34);
		for(int i=0;i<=10;i++) {
			al.add(i);
		}
		System.out.println(al);
		System.out.println(al.size());
		
		HashSet<Integer>hs=new HashSet<>(al);
		System.out.println(hs);
		System.out.println(hs.size());

	}

}
