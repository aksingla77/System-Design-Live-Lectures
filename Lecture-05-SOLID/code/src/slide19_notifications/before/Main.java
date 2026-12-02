package slide19_notifications.before;

public class Main {
    public static void main(String[] args) {
        new NotificationService().orderPlaced("asha@mail.com");

        // 1. SMS? Rewrite NotificationService.
        // 2. A test of orderPlaced() sends a real email. There is no way to stop it:
        new NotificationService().orderPlaced("test-user@mail.com");
    }
}
