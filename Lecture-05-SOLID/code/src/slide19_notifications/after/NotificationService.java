package slide19_notifications.after;

class NotificationService {
    private final MessageSender sender;

    NotificationService(MessageSender sender) {
        this.sender = sender;           // handed in
    }

    void orderPlaced(String user) {
        sender.send(user, "Order placed");
    }
}
