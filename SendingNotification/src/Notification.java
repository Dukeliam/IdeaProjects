public class Notification {

    public static String send(String type) {
        if (type.equals("email")) {
            System.out.println("Sending email");
        } else if (type.equals("sms")) {
            System.out.println("Sending SMS");
        } else if (type.equals("push")) {
            System.out.println("Sending Push notification");
        }
    }
}
