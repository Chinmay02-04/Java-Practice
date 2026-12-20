package Data;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
public class GenDemo {

	public static void main(String[] args) {
		ArrayList<String> al=new ArrayList();
		al.add("Rajamouli");
		al.add("Keeravani");
		al.add("Bahubali");
		al.add("Devasena");
		al.add("Ballala");
		al.add("Kattapa");
		al.add("Rajamatha");
		al.add("Bijaladeva");
		al.add("Kalakeya");
		
		System.out.println(al);
		
		
//		for(String o:al) {
//			System.out.println(o);
//		Iterator<String>itr=al.iterator();
//		while(itr.hasNext()) {
//			System.out.println(itr.hasNext());
//			if(itr.next().contains("Ballala")) {
//				itr.remove();
//			}
//		}
//		}
//		for(String str:al) {
//			System.out.println(str);
//		}
		
		
		ListIterator<String>ltr=al.listIterator();
		while(ltr.hasNext()) {
			if(ltr.next().contains("Kalakeya")) {
				ltr.set("Shivagami");
			}
		}
		System.out.println();
		for(String str:al) {
			System.out.println(str);
		}
		System.out.println();
		System.out.println("==== Reverse ====");
		System.out.println();
		while(ltr.hasPrevious()) {
				System.out.println(ltr.previous());

		}
		
	}

}
