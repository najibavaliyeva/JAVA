public class Notification {
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }


    @Override
    public String toString() {
        return "Notification{" +
                "recipient='" + recipient + '\'' +
                ", message='" + message + '\'' +
                '}';
    }

    public String recipient;
    public String message;

    public void send(){
        System.out.println("Notify...");
    }

}


