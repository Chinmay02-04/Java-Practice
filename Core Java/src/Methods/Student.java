package Methods;
public class Student {
	
	public void acceptMarks(int a[]) {
		System.out.println("Marks Accepted Successfully");
	}
	public int calculateTotal(int a[]) {
		int tot=0;
		for(int i=0;i<a.length;i++) {
		tot=tot+a[i];
		}
		System.out.println("Total Marks : "+tot);
		return tot;
	}
	public int calculateAvg(int a[]) {
		int avg=calculateTotal(a)/a.length;
		System.out.println("Average of Marks : "+avg);
		return avg;
	}
	public String findGrade(int calculateAvg) {
		String ch;
		if(calculateAvg>90 && calculateAvg<100)
		{
			ch="A+";
		}
		else if(calculateAvg>80 && calculateAvg<89)
		{
			ch="A";
		}
		else if(calculateAvg>70 && calculateAvg<79)
		{
			ch="B";
		}
		else if(calculateAvg>60 && calculateAvg<69)
		{
			ch="C";
		}
		else
		{
			ch="Fail";
		}
		return ch;
	}
	public void displayResult(int a[]) {
		int avgres=calculateAvg(a);
		String grade=findGrade(avgres);
		System.out.println("Grade : "+grade);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {90,89,80,95,86};
		Student s=new Student();
		s.acceptMarks(a);
		s.displayResult(a);
		
		

	}

}
