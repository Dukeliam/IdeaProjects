public class EmailStrategy implements NotificationStrategy{

    @Override
    public boolean sendStrategy(String message) {
        System.out.println("Email sent: " + message);
        return true;
    }
}
