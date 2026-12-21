package wrapper;

public class Autoboxing {				//converting primitive to object

	public static void main(String[] args) {
//		int a=20;
//		Integer b=a;
//		Integer c=Integer.valueOf(a);
//		System.out.println(a+" "+b+" "+c);
//		
//		String s="300";   //cant convert directly string to integer(Integer i=s not possible)
//		//String s="3001bsf";	get number format exception , not convert to integer
//		Integer i=Integer.valueOf(s);
//		System.out.println(i);
//		
//		Integer j=10;
//		String s1=j.toString();
//		String s2=String.valueOf(j);
//		System.out.println("s1 : "+s1);
//		System.out.println("s2 : "+s2);

		Integer i=900;
		Integer j=i;
		System.out.println(i==j);
		i=i+900;
		System.out.println(i==j);
		
		
	}

}
