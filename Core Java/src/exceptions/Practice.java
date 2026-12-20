package exceptions;

public class Practice {
// 1. Online Shopping – Insufficient Stock
//	public static void main(String[] args) {
//		int avail=10;
//		int quantity=15;
//		try {
//		if(quantity>avail) {
//			throw new StockNotAvailableException("Not Availabe");
//		}
//		else {
//			System.out.println("Order Placed Successfully");
//		}
//		}catch(Exception e) {
//			System.out.println(e.getMessage());
//		}
//		
//	}
//}
//
//class StockNotAvailableException extends Exception{
//	StockNotAvailableException(String message){
//		super(message);
//	}
	
	
	//2. ATM – Insufficient Balance
//	public static void main(String[] args) {
//		int bal=20000;
//		int wamt=1000;
//		try {
//		if(wamt>bal) {
//			throw new InsufficientBalanceException("Insufficient Balance");
//		}
//		else {
//			int avail=bal-wamt;
//			
//			System.out.println("Amount : " +wamt+ " Withdraw successful");
//			System.out.println("Available balance : "+avail);
//		}
//		}
//		catch(RuntimeException e) {
//			System.out.println(e.getMessage());
//		}
//		
//	}
//	}
//	class InsufficientBalanceException extends RuntimeException{
//		InsufficientBalanceException(String message){
//			super(message);
//		}
//	}

	
//	//3. Student – Invalid Marks
//	public static void main(String[] args) {
//		int marks=105;
//		try {
//		if(marks<0 || marks>100) {
//			throw new InvalidMarksException("Invalid Marks");
//		}
//		if(marks<35) {
//			throw new FailException("Fail");
//		}
//		else {
//			System.out.println("Pass");
//		}
//		}catch(InvalidMarksException e) {
//			System.out.println(e.getMessage());
//		}catch(Exception e) {
//			System.out.println(e.getMessage());
//		}
//		}
//	}
//class FailException extends Exception{
//	FailException(String msg){
//	super(msg);
//	}
//}
//class InvalidMarksException extends Exception{
//	InvalidMarksException(String msg){
//		super(msg);
//	}
//}

//	//4. Railway Reservation – No Seats
//	public static void main(String args[]) {
//		int avail=100;
//		int req=123;
//		try {
//		if(req>avail) {
//			throw new NoSeatsAvailableException("No Seats Available");
//		}
//		else {
//			System.out.println("seats booked");
//		}
//		}catch(Exception e){
//			System.out.println(e.getMessage());
//		}
//	}
//}
//class NoSeatsAvailableException extends Exception{
//	NoSeatsAvailableException(String msg){
//		super(msg);
//	}
//}

	
	
//	//5. Online Shopping – Invalid Product Price
//	public static void main(String[] args) {
//		int price=0;
//		int quantity=3;
//		try {
//		if(price<=0) {
//			throw new InvalidPriceException("Invalid Price");
//		}
//		else {
//			int tot=(price*quantity);
//			System.out.println("Total Amount : "+tot);
//		}
//		}catch(Exception e) {
//			System.out.println(e.getMessage());
//		}
//	}
//}
//class InvalidPriceException extends Exception{
//	InvalidPriceException(String msg){
//		super(msg);
//	}
//}
	
	
//	
//	//1. Hospital – Invalid Patient Age
//	
//	static void ValidAge(int age)throws InvalidPatientAgeException {
//		
//		if(age<0 || age>120) {
//			throw new InvalidPatientAgeException("Invalid Patient Age");
//		}
//		else {
//			System.out.println("Patient Registered Successfully");
//		}
//		
//	}
//	
//	public static void main(String[] args) {
//		try {
//		ValidAge(145);
//		}catch(Exception e) {
//			System.out.println(e.getMessage());
//		}
//	}
//}
//class InvalidPatientAgeException extends Exception{
//	InvalidPatientAgeException(String msg){
//		super(msg);
//	}
//}
	
	
	
//	//2. Mobile Recharge – Minimum Recharge
//	static void Recharge(int amt)throws MinimumRechargeException{
//		if(amt<10) {
//			throw new MinimumRechargeException("with this amout recharge is not possible");
//		}
//		else {
//			System.out.println("Recharge Successful");
//		}
//	}
//	
//	public static void main(String[] args)  {
//		try {
//		Recharge(100);
//		}catch(Exception e) {
//			System.out.println(e.getMessage());
//		}
//	}
//}
//class MinimumRechargeException extends Exception{
//	MinimumRechargeException(String msg){
//		super(msg);
//	}
//}
	
	
//	static void issued(int max,int req)throws BookLimitExceededException {
//		if(req>max) {
//			throw new BookLimitExceededException("Book Limit Exceeded");
//		}
//			else {
//				System.out.println("Books Issued Successfully");
//			}
//		}
//	
//	public static void main(String[] args) {
//		try {
//			issued(3,5);
//		}catch(Exception e) {
//			System.out.println(e.getMessage());
//		}
//	}
//}
//
//class BookLimitExceededException extends Exception{
//	BookLimitExceededException(String msg){
//		super(msg);
//	}
//}

	
	static void experience(int exp)throws Exception{
		if(exp<0) {
			throw new NegativeExperienceException("Wrong Experience");
		}
		else if(exp>40) {
			throw new MaximumExperienceException("Maximum Experience");
		}
		else {
			System.out.println("Valid Experience");
		}
	}
	
	public static void main(String[] args) {
		try {
			experience(45);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
}
class NegativeExperienceException extends Exception{
	NegativeExperienceException(String msg){
		super(msg);
	}
}
class MaximumExperienceException extends Exception{
	MaximumExperienceException(String msg){
		super(msg);
	}
}