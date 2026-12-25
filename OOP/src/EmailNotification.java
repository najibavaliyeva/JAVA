public class EmailNotification extends Notification {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    public void send() {
        System.out.println("Email send = " + recipient+" " + message);
    }

    @Override
    public String toString() {
        return "EmailNotification{" +
                "recipient='" + recipient + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
