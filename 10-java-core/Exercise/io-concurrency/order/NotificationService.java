package order;

public class NotificationService {
    public void sendConfirmation(Order order) {
        try {
            Thread.sleep(400);
        } catch (InterruptedException e) {
        }
        System.out.println("Notification sent");
    }
}
