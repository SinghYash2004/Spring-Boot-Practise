package in.YashPratap.notification;

public class SmsService implements NotificationService{

    @Override
    public void sendNotification(){
        System.out.println("SMS Notification Sent to Customer");
    }
}
