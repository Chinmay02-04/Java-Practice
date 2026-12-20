package Data;

public class EmployeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employe e1=new Employe(123, "Chinmay");
		Employe e2=new Employe(124, "Jashu");
		Employe e3=new Employe(125, "Shinu");
		Employe e4=new Employe(126, "Keerthi");
		
		Employe e[]= {e1,e2,e3,e4};
for(Employe ee:e)
{
	System.out.println(ee);
}
	}

}
