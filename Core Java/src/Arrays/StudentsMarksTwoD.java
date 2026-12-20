package Arrays;

public class StudentsMarksTwoD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [][]marks= {
				{80,90,60},
				{85,90,95},
				{70,75,80},
		};
		for(int i=0;i<marks.length;i++) {
			int total=0;
			for(int j=0;j<marks[i].length;j++) {
				total=total+marks[i][j];
			}
			System.out.println("Total Marks of Student "+(i+1)+" : "+total);
		}
	}

}
