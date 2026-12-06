package in.YashPratap;

import in.YashPratap.notification.EmailService;
import in.YashPratap.notification.NotificationService;

public class Main {
    static void main(String[] args) {

        NotificationService notification = new EmailService();
        OrderService order = new OrderService(notification);
        order.placeOrder();
    }
}
