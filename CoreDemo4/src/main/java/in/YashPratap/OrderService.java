package in.YashPratap;

import in.YashPratap.notification.EmailService;
import in.YashPratap.notification.NotificationService;

public class OrderService {

    NotificationService notification;

    public OrderService(NotificationService notification){
        this.notification = notification;
    }

    public void placeOrder(){
        System.out.println("Order Placed");
        notification.sendNotification();
    }
}
