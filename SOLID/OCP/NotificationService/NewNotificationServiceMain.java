import java.util.List;

class NotificationService {
    List<NotificationChannel> notificationChannel;
    public NotificationService(List<NotificationChannel> notificationChannel){
        this.notificationChannel = notificationChannel;
    }
    public void sendNotification(String message) {
        for (NotificationChannel channel : notificationChannel) {
            channel.send(message);
        }
    }
}

// Usage
public class NewNotificationServiceMain {
    public static void main(String[] args) {
        List<NotificationChannel> channels = List.of(
            new EmailChannel(),
            new SMSChannel(),
            new PushChannel(),
            new SlackChannel()
        );
        NotificationService service = new NotificationService(channels);
        service.sendNotification(("Your notification has shipped!"));
    }
}

// TODO: Define a NotificationChannel interface with a send(message) method.
interface NotificationChannel{
    void send(String message);
}

class EmailChannel implements NotificationChannel{
    public void send(String message){
        System.out.println("Sending EMAIL: " + message);
    }
}

class SMSChannel implements NotificationChannel{
    public void send(String message){
        System.out.println("Sending SMS: " + message);
    }
}

class PushChannel implements NotificationChannel{
    public void send(String message){
        System.out.println("Sending PUSH: " + message);
    }
}

class SlackChannel implements NotificationChannel{
    public void send(String message){
        System.out.println("Sending SLACK: " + message);
    }
}

// TODO: Create EmailChannel, SMSChannel, PushChannel, and SlackChannel.
// TODO: Refactor NotificationService to accept a NotificationChannel.