package exceptions;

public class Student {

	int id;
	String name;
	int m1,m2,m3;
	int total;
	double percentage;
	
	Student(int id,String name,int m1,int m2,int m3){
		this.id=id;
		this.name=name;
		this.m1=m1;
		this.m2=m2;
		this.m3=m3;
	}
	public void validate() {
		if(m1<0 || m2<0 || m3<0 || m1>100 || m2 >100 || m3>100) {
			throw new InvalidMarksException(" Marks should be between 0 and 100!");
		}
	}
	public void cal() {
		total=m1+m2+m3;
	}
	public void percent() {
		percentage=(total/300.0)*100;
	}
	public void checkResult() {
		if(m1<35 || m2<35 || m3<35) {
			throw new FailException("Student failed in one or more subjects!");
		}
	}
	public void display() {
		System.out.println("Student Id : "+id);
		System.out.println("Student Name : "+name);
		System.out.println("Marks : "+m1+", "+m2+", "+m3);
		System.out.println("Total Marks : "+total);
		System.out.println("Percentage : "+name);
		System.out.println("percentage : "+percentage+ "%");
		System.out.println("Result : PASS");
	}
	
	public static void main(String[] args) {
		Student s=new Student(102,"Kumar",80,120,90);
		try {
		s.validate();
		s.cal();
		s.percent();
		s.checkResult();
		s.display();
		}catch(InvalidMarksException e) {
			System.out.println("Error : "+e.getMessage());
		}
		catch(FailException f) {
			System.out.println("Error : "+f.getMessage());
		}
	}

}
class InvalidMarksException extends RuntimeException{
	InvalidMarksException(String msg){
		super(msg);
	}
}

class FailException extends RuntimeException{
	FailException(String msg){
		super(msg);
	}
}
