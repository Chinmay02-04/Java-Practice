package strings;

public class Builder {

	public static void main(String[] args) {
		StringBuilder sb=new StringBuilder("Java");
		
		System.out.println(sb.append(" Programming"));
		
		System.out.println(sb.length());
		System.out.println(sb.reverse());
		System.out.println(sb.delete(2, 3));
		System.out.println(sb.capacity());
		System.out.println(sb.insert(0, "Core"));

	}

}
