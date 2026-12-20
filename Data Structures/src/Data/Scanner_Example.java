package Data;
import java.util.Scanner;
public class Scanner_Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Product id ");
		int id=sc.nextInt();
		
		System.out.print("Enter Product Name ");
		String name=sc.next();
		
		System.out.print("Enter Product Quatity ");
		int quantity=sc.nextInt();
		
		
		//System.out.print("Enter Product available ");
		boolean available=true;
		
		System.out.print("Enter Product Price ");
		int price=sc.nextInt();
		
		System.out.print("Enter Product Discount");
		int discount=sc.nextInt();
		int amt=price*quantity;
		int amount_dis=(amt*discount)/100;
		int famt=amt-amount_dis;
		
		System.out.print("Enter Product Code ");
		int code=sc.nextInt();
		
		System.out.print("Enter Product Company Code ");
		char ccode=sc.next().charAt(0);
		
		
		System.out.println();
		
		
		System.out.println("Product ID : "+id);
		System.out.println("Product Name : "+name);
		System.out.println("Product Quantity : "+quantity);
		System.out.println("Product Available : "+available);
		System.out.println("Product Price : "+price);
		System.out.println("Discount : "+discount);
		System.out.println("Amount After Discount : "+famt);
		System.out.println("Product Code : "+code);
		System.out.println("Product Company Code : "+ccode);
		System.out.println("The Description : The item is good .");
		

	}

}
