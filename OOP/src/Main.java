//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    Notification[]  notifications = {
            new SmsNotification(
                    "idvieshgia","Message done"
            ),
            new EmailNotification(
                    "dchfrdjh","Email message done"
            )

    };
        for (Notification notification : notifications) {
            notification.send();
        }
}
}