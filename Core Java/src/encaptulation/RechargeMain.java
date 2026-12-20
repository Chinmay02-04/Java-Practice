package encaptulation;

public class RechargeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Recharge r1=new Recharge("9052000074","Krishna",350);
		Recharge r2=new Recharge("63004754","Chinmay",745);
		Recharge r3=new Recharge("8297134092","Shinu",8);
		r1.setMobile();
		r1.setAmt(350);
		//System.out.println(r1.getMobile());
		System.out.println(r1.getName());
		//System.out.println(r1.getAmt());
		System.out.println("==========================================");
		r2.setMobile();
		r2.setAmt(745);
		//System.out.println(r2.getMobile());
		System.out.println(r2.getName());
		//System.out.println(r2.getAmt());
		System.out.println("==========================================");
		r3.setMobile();
		r3.setAmt(8);
		//System.out.println(r3.getMobile());
		System.out.println(r3.getName());
		//System.out.println(r3.getAmt());
	}

}
