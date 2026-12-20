package Data;

import java.util.HashSet;

public class Emp {
	private int id;
	private String name;
	private int salary;
	
	Emp(int id,String name,int salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	public String toString() {
		return "[id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
	 
	
	public static void main(String[] args) {
		HashSet<Emp> emp=new HashSet();
		Emp emp1=new Emp(1,"Chinmay",50000);
		Emp emp2=new Emp(2,"Jashu",45000);
		Emp emp3=new Emp(3,"Shinu",150000);
		Emp emp4=new Emp(1,"Chinmay",50000);
		
		emp.add(emp1);
		emp.add(emp2);
		emp.add(emp3);
		emp.add(emp4);
		
		for(Emp e:emp) {
			System.out.println(emp);
		}
	}

}

