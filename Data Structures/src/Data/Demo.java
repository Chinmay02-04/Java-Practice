package Data;

import java.util.Vector;

public class Demo {

	public static void main(String[] args) {
		Vector al=new Vector();
		System.out.println("Initialize size : "+al.size());
		System.out.println("Initialize Capacity : "+al.capacity());
		al.add(23);
		al.add(new Integer(89));
		al.add(null);
		al.add("Chinmay");
		al.add("Chinmay");
		al.add("Chinmay");
		al.add("Chinmay");
		al.add('b');
		al.add(true);
		al.add(890.83);
		al.add(53);	
		System.out.println("Final size : "+al.size());
		System.out.println("Final Capacity : "+al.capacity());
		System.out.println(al);

	}

}
