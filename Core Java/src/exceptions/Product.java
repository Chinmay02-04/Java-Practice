package exceptions;

public class Product {
	
	int pid;
	String pname;
	int price;
	int quantity;
	
	Product(int pid,String pname,int price,int quantity){
		this.pid=pid;
		this.pname=pname;
		this.price=price;
		this.quantity=quantity;
	}
	
	
	public static void main(String[] args) {
		Inventory inv=new Inventory();
		try {
			inv.addProduct(new Product(101,"Laptop",45000,10));
			inv.addProduct(new Product(102,"Mouse",500,20));
			inv.addProduct(new Product(103,"Keyboard",1200,15));
			
			inv.displayProducts();
			inv.sellProduct(101, 3);
			inv.sellProduct(101, 10);
		}catch(InvalidProductException e) {
			System.out.println("Error : "+e.getMessage());
		}catch(InsufficientStockException e) {
			System.out.println("Error : "+e.getMessage());
		}catch(ProductNotFoundException e) {
			System.out.println("Error : "+e.getMessage());
		}
		inv.displayProducts();
	}
}


class Inventory{
	Product[] pd=new Product[5];
	int cnt=0;
	public void addProduct(Product p) {
		if(p.price<=0 || p.quantity<0) {
			throw new InvalidProductException("Invalid Product");
		}
		if(cnt==5) {
			throw new InvalidProductException("Inventory is full");
		}
		for(int i=0;i<cnt;i++) {
			if(pd[i].pid==p.pid) {
				throw new InvalidProductException("Duplicate Product Id"); 
			}
		}
		pd[cnt]=p;
		cnt++;
		System.out.println("Product added successfully");
	}
	
	public void sellProduct(int pid,int quantity) {
		
		if(quantity<=0) {
			throw new InvalidProductException("Invalid Selling Quantity");
		}
		
		for(int i=0;i<cnt;i++) {
			if(pd[i].pid==pid) {
				if(quantity>pd[i].quantity) {
					throw new InsufficientStockException(" Insufficient Stock\n Requested Quantity : "+quantity+"\n Availabe Stock : "+pd[i].quantity);
				}
				
				pd[i].quantity-=quantity;
				System.out.println("Product sold successfully");
				System.out.println("Sold Quantity : "+quantity);
				System.out.println("Remaining Stock : "+pd[i].quantity);
				return;
			}
		}
		throw new ProductNotFoundException("Product not found");
	}
	
	public void displayProducts(){
		System.out.println("----Product Inventory----");
		for(int i=0;i<cnt;i++) {
			System.out.println("Product Id : "+pd[i].pid);
			System.out.println("Product Name : "+pd[i].pname);
			System.out.println("Price : "+pd[i].price);
			System.out.println("Quantity : "+pd[i].quantity);
			System.out.println("================================");
		}
	}
	
}

class InvalidProductException extends RuntimeException{
	InvalidProductException(String msg){
		super(msg);
	}
}
class InsufficientStockException extends RuntimeException{
	InsufficientStockException(String msg){
		super(msg);
	}
}
class ProductNotFoundException extends RuntimeException{
	ProductNotFoundException(String msg){
		super(msg);
	}
}
