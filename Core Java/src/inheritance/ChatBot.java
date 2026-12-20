package inheritance;

class ChatBot {
	private int botid;
	private String botname;
	private String version;
	private String devname;
	private String apikey;
	
	public ChatBot(int botid, String botname,String version,String devname,String apikey) {
		this.botid=botid;
		this.botname=botname;
		this.version=version;
		this.devname=devname;
		this.apikey=apikey;
	}
	public String getapikey() {
		return apikey;
	}
	public void setapikey(String apikey) {
		this.apikey=apikey;
	}
	
	public void response(String prompt) {
		System.out.println("Generating ChatBot Response");
	}
	
}
