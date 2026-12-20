package inheritance;

class CustomerSupportBot extends ChatBot {
	
	public CustomerSupportBot(int botid, String botname,String version,String devname,String apikey) {
		super(botid,botname,version,devname,apikey);
	}
	
	@Override
	public void response(String prompt) {
		System.out.println("Customer Support Bot");
		System.out.println("Handling Customers query : "+prompt);
	}

}
