package Data;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class MapDemo {

	public static void main(String[] args) {
		HashMap<Integer,String> hm=new HashMap();
		hm.put(1, "Chinmay");
		hm.put(2, "Shinu");
		hm.put(1, "Jashu");
		hm.put(1, "Vicky");
		hm.put(5, "sonu");
		
//		hm.put("Chinmay", 1);
//		hm.put("Jashu", 1);
//		hm.put("Shinu", 2);
//		
		hm.put(null, null);
		hm.put(null, "ravi");
		
		System.out.println(hm);
		System.out.println(hm.containsKey(2));
		System.out.println(hm.getOrDefault(2, "Krishna"));
		System.out.println(hm.size());
		
		System.out.println("--------------------------------------");
		Set<Entry<Integer,String>> set=hm.entrySet();
		Iterator<Entry<Integer,String>>itr=set.iterator();
		while(itr.hasNext()) {
			Entry<Integer,String> fres=itr.next();
			System.out.println(fres.getKey()+" "+fres.getValue());
}
		
	}

}
