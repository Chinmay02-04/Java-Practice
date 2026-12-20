package Data;
import java.util.TreeSet;
public class TreeSetDemo {

	public static void main(String[] args) {
		TreeSet<String> ts=new TreeSet();
		ts.add("Chinmay");
		ts.add("Shinu");
		ts.add("Jashu");
		ts.add("Hema");
		ts.add("Vicky");
		ts.add("San");
		
		System.out.println(ts);
		System.out.println(ts.descendingSet());
	}

}
