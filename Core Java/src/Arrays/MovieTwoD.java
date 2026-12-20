package Arrays;

public class MovieTwoD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] seats= {
				{1,0,1,1},
				{0,0,1,1},
				{1,1,0,1},
		};
		for(int i=0;i<seats.length;i++) {
			for(int j=0;j<seats[i].length;j++) {
				if(seats[i][j]==1) {
					System.out.print("Booked"+" ");
				}
				else {
					System.out.print("Available"+" ");
				}
			}
			System.out.println();
		}

	}

}
