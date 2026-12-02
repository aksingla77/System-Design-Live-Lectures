package slide19_notifications.after;

class EmailSender implements MessageSender {
    @Override
    public void send(String to, String message) {
        System.out.println("REAL EMAIL to " + to + ": " + message);
    }
}
