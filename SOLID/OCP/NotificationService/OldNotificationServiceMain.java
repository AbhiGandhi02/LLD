class NotificationService {
    public void sendNotification(String channel, String message) {
        if ("Email".equals(channel)) {
            System.out.println("Sending EMAIL: " + message);
            // Email-specific logic (SMTP, templates, etc.)
        } else if ("SMS".equals(channel)) {
            System.out.println("Sending SMS: " + message);
            // SMS-specific logic (Twilio, carrier API, etc.)
        } else {
            throw new IllegalArgumentException("Unknown channel: " + channel);
        }
    }
}

// Usage
public class OldNotificationServiceMain {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.sendNotification("Email", "Your order has shipped!");
        service.sendNotification("SMS", "Your order has shipped!");
    }
}

// TODO: Define a NotificationChannel interface with a send(message) method.
// TODO: Create EmailChannel, SMSChannel, PushChannel, and SlackChannel.
// TODO: Refactor NotificationService to accept a NotificationChannel.