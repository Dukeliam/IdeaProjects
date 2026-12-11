public class SmsStrategy implements NotificationStrategy{

    @Override
    public boolean sendStrategy(String message) {
        System.out.println("SMS sent: " + message);
        return false;
    }

}
