package inheritance;

class CodeAssistantBot extends ChatBot {
	public CodeAssistantBot(int botid, String botname,String version,String devname,String apikey) {
		super(botid,botname,version,devname,apikey);
	}
	
	@Override
	public void response(String prompt) {
		System.out.println("Code Assistant Bot");
		System.out.println("Generating code for : "+prompt);
	}
}
