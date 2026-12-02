package slide19_notifications.after;

public class Main {
    public static void main(String[] args) {
        new NotificationService(new EmailSender()).orderPlaced("asha@mail.com");
        new NotificationService(new SmsSender()).orderPlaced("98450 12345");

        // A test: no real email goes out
        FakeSender fake = new FakeSender();
        new NotificationService(fake).orderPlaced("test-user");
        System.out.println("Test: sent " + fake.getCount() + " message, \"" + fake.getLastMessage() + "\"");
    }
}
