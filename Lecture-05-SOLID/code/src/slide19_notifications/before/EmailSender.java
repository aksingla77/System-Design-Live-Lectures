package slide19_notifications.before;

class EmailSender {
    void send(String to, String message) {
        System.out.println("REAL EMAIL to " + to + ": " + message);
    }
}
