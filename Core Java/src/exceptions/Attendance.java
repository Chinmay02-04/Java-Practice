package exceptions;

public class Attendance {
	public static void valid(int attendance) {
		if(attendance<75) {
			throw new AttendanceValidException("Attendance is Lower");
		}
		System.out.println("Valid Attendance");
	}
	public static void main(String[] args) {
		try {
		valid(63);
		}catch(RuntimeException e) {
			System.out.println(e.getMessage());
		}
	}

}
