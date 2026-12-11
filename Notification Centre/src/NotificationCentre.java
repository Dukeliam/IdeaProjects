public class NotificationCentre {

    private NotificationStrategy strategy;

    public void setStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public NotificationStrategy getStrategy() {
        return strategy;
    }

    public boolean sendNotification(String message) {
        return strategy.sendStrategy(message);
    }

}
