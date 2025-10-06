// Abstract class Notification
abstract class Notification {
    // Abstract method to send notification
    abstract void send(String to, String msg);

    // Method to return type of notification
    String getType() {
        return this.getClass().getSimpleName();
    }
}

// Email Notification
class EmailNotification extends Notification {
    @Override
    void send(String to, String msg) {
        System.out.println("Sending Email to " + to + " with message: " + msg);
    }
}

// SMS Notification
class SMSNotification extends Notification {
    @Override
    void send(String to, String msg) {
        System.out.println("Sending SMS to " + to + " with message: " + msg);
    }
}

// Push Notification
class PushNotification extends Notification {
    @Override
    void send(String to, String msg) {
        System.out.println("Sending Push Notification to " + to + " with message: " + msg);
    }
}

// Notification Service
class NotificationService {
    void notifyUser(Notification notification, String to, String msg) {
        System.out.println("Notification Type: " + notification.getType());
        notification.send(to, msg);
    }
}

// Main class
public class Pract2BNotificationSystem{
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        Notification email = new EmailNotification();
        Notification sms = new SMSNotification();
        Notification push = new PushNotification();

        service.notifyUser(email, "sujit@example.com", "Welcome to our service!");
        service.notifyUser(sms, "9876543210", "Your OTP is 1234");
        service.notifyUser(push, "User123", "You have a new alert");
    }
}
