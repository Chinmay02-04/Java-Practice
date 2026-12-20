package Oop;

public class Student_Details {
	int id;
	String name;
	String course;
	static{
		System.out.println("Student Management System Started");
	}
	
	{
		System.out.println("Student Object Created");
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.print(Project());
		Student_Details sd=new Student_Details();
		Student_Details sd1=new Student_Details();
		System.out.println("\nStudent 1");
		sd.id=1;
		sd.name="Ravi";
		sd.course="Java";
		System.out.println("ID : "+sd.id);
		System.out.println("Name : "+sd.name);
		System.out.println("Course : "+sd.course);
		
		System.out.println("\nStudent 2");
		
		sd1.id=2;
		sd1.name="Priya";
		sd1.course="Python";
		System.out.println("\nID : "+sd1.id+"\nName : "+sd1.name+"\nCourse : "+sd1.course);
		
		

	}

}
