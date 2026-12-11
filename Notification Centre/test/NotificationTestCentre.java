import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NotificationTestCentre {

    @Test
    public void testThatNotificationCentreCanAccept_SMS_Strategy() {
        NotificationCentre notification = new NotificationCentre();
        SmsStrategy sms = new SmsStrategy();

        notification.setStrategy(sms);
        assertSame(sms, notification.getStrategy());
    }

    @Test
    public void testThatNotificationCentreCanAcceptEmailStrategy() {
        NotificationCentre notification = new NotificationCentre();
        SmsStrategy sms = new SmsStrategy();
        EmailStrategy email = new EmailStrategy();

        notification.setStrategy(sms);
        notification.setStrategy(email);
        assertSame(email, notification.getStrategy());
    }
    @Test
    public void testThatNotificationCentreCanAcceptPushNotificationStrategy() {
        NotificationCentre notification = new NotificationCentre();
        SmsStrategy sms = new SmsStrategy();
        EmailStrategy email = new EmailStrategy();
        PushNotificationStrategy push = new PushNotificationStrategy();

        notification.setStrategy(sms);
        notification.setStrategy(email);
        notification.setStrategy(push);
        assertSame(push, notification.getStrategy());
    }

    @Test
    public void testThatNotificationCentreCanSendMessage() {
        NotificationCentre notification = new NotificationCentre();
        SmsStrategy sms = new SmsStrategy();

        notification.setStrategy(sms);
        boolean result = notification.sendNotification("Hello!");
        assertTrue(result);
    }

    @Test
    public void testThatNotificationCentreReturnsFalseWhenDeliveryFails() {
        NotificationCentre notification = new NotificationCentre();
        SmsStrategy sms = new SmsStrategy();

        notification.setStrategy(sms);

        boolean result = notification.sendNotification("Hello!");
        assertFalse(result);
    }

    @Test
    public void testThatNotificationCentreCanSendEmailMessageSuccessfully() {
        NotificationCentre notification = new NotificationCentre();
        EmailStrategy email = new EmailStrategy();

        notification.setStrategy(email);
        boolean result = notification.sendNotification("Bro");
        assertTrue(result);
    }

    @Test
    public void testThatNotificationCentreCanSendPushNotificationSentSuccessfully() {
        NotificationCentre notification = new NotificationCentre();
        PushNotificationStrategy push = new PushNotificationStrategy();

        notification.setStrategy(push);
        boolean result = notification.sendNotification("Bro");
        assertTrue(result);
    }

    @Test
    public void testThatNotificationCanSwitchFromSmsToEmail() {
        NotificationCentre notification = new NotificationCentre();
        SmsStrategy sms = new SmsStrategy();
        EmailStrategy email = new EmailStrategy();

        notification.setStrategy(sms);
        notification.setStrategy(email);
        boolean result = notification.sendNotification("Haffa");
        assertTrue(result);
    }
}
