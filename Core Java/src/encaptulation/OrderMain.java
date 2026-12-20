package encaptulation;

public class OrderMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Order o1=new Order();
		o1.setid(1);
		o1.setname("Chinmay");
		o1.setamt(500);
		o1.setstatus("Delivered");
		
		System.out.println("\nOrderId : "+o1.getid()+"\nCustomer Name : "+o1.getname()+"\nAmount : "+o1.getamt()+"\nOrder Status : "+o1.getstatus());

		
		System.out.println("=============================================");
		Order o2=new Order();
		o2.setid(2);
		o2.setname("Jashu");
		o2.setamt(-900);
		o2.setstatus("Want");
		System.out.println("\nOrderId : "+o2.getid()+"\nCustomer Name : "+o2.getname()+"\nAmount : "+o2.getamt()+"\nOrder Status : "+o2.getstatus());
	}

}
