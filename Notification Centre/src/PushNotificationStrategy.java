public class PushNotificationStrategy implements NotificationStrategy{

    @Override
    public boolean sendStrategy(String message) {
        System.out.println("Push Notification: " + message);
        return true;
    }
}
