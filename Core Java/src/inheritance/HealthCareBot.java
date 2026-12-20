package inheritance;

class HealthCareBot extends ChatBot {
	public HealthCareBot(int botid, String botname,String version,String devname,String apikey) {
		super(botid,botname,version,devname,apikey);
	}
	
	@Override
	public void response(String prompt) {
		System.out.println("Health Care Bot");
		System.out.println("Providing health information for : "+prompt);
	}

}
