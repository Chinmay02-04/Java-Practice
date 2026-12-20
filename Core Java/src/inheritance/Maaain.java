package inheritance;
public class Maaain {

    public static void main(String[] args) {

        ChatBot bot;

        bot = new CustomerSupportBot(101, "SupportBot", "1.0", "ABC", "KEY101");
        bot.response("Where is my order?");

        System.out.println();

        bot = new CodeAssistantBot(102, "CodeBot", "2.0", "XYZ", "KEY102");
        bot.response("Write a Java program");

        System.out.println();

        bot = new HealthCareBot(103, "HealthBot", "1.5", "PQR", "KEY103");
        bot.response("What is a balanced diet?");
    }
}
