public class SmsNotification extends Notification {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String toString() {
        return "SmsNotification{" +
                "recipient='" + recipient + '\'' +
                ", message='" + message + '\'' +
                '}';
    }

    public void send() {
        System.out.println("Sms send = " + recipient +" " + message);
    }

}
