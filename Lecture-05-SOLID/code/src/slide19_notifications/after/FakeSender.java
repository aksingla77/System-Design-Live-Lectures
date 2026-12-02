package slide19_notifications.after;

// For tests: sends nothing, only remembers what it was asked to send
class FakeSender implements MessageSender {
    private int count = 0;
    private String lastMessage;

    @Override
    public void send(String to, String message) {
        count++;
        lastMessage = message;
    }

    int getCount() {
        return count;
    }

    String getLastMessage() {
        return lastMessage;
    }
}
