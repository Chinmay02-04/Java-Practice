package Data;

import java.util.ArrayList;

public class ArrayListEx {

	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add(34);
		al.add("Chinmay");
		al.add("Bandla");
		al.add(null);
		al.add(3023.445);
		al.add(true);
		al.add("Chinnari");
		System.out.println(al);
		System.out.println(al.contains("Chinmay Bandla"));
		System.out.println(al.get(2));
		System.out.println(al.isEmpty());
		System.out.println(al.size());
		System.out.println(al.remove(2));
		System.out.println(al.size());
		System.out.println(al.set(2, "Shinu"));
		System.out.println(al);
		
		System.out.println("Array List 2");
		ArrayList al2=new ArrayList();
		al2.add("Chinmay");
		al2.add(465);
		al2.add("34");
		al2.add("Bandla");
		al2.add("Code");
		al2.add(null);
		
		al.add(al2);
		System.out.println(al);
		al.add(al2);
		System.out.println(al);
		
		al.remove(al2);
		System.out.println(al);
		
		
		System.out.println(al);
		
		
		
		System.out.println("Array List 3");
		ArrayList al3=new ArrayList();
		for(int i=0;i<8;i++) {
			al3.add(i);
		}
		for(Object num:al3) {
			Integer i=(Integer)num;
			if(i%2==0) {
				System.out.print("Even Numbers : "+i);
			}
		}
		

	}

}
