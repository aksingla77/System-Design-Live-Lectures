package slide19_notifications.before;

class NotificationService {
    private final EmailSender sender = new EmailSender();   // creates its own dependency

    void orderPlaced(String user) {
        sender.send(user, "Order placed");
    }
}
