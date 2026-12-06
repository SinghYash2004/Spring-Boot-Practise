package in.YashPratap.notification;

public class PopUpNotification implements NotificationService{

    @Override
    public void sendNotification(){
        System.out.println("PopUp Notification Sent to Customer");
    }
}
