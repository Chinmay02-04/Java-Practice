package Oop;

public class Student {
	int sid;
	String sname;
	static String college="GCET";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student();
		Student s2=new Student();
		s1.sid=100;
		s1.sname="Chinmay";
		//System.out.println(s1);
		//System.out.println(s2);
		System.out.println(s1.sname);
		System.out.println(s1.college);
		System.out.println(s1.sid);
		s1.sname="Jashu";
		System.out.println(s1.sname);
		System.out.println(s2.college);
		System.out.println(s2.sname);
		String college="Code"; 						
		System.out.println(s2.college);
		college="Lakshya";
		System.out.println(college);
		System.out.println(s1.college);

	}

}
