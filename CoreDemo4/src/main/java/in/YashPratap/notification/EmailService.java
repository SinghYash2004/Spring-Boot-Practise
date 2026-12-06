package in.YashPratap.notification;

public class EmailService implements NotificationService{

    @Override
    public void sendNotification(){
        System.out.println("Email Notification Sent to Customer");
    }
}
