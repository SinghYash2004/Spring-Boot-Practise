package in.YashPratapStrikes;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        //get Bean by id/name & casting is required
//        OrderService order = (OrderService) context.getBean("orderService1");
//        order.placeOrder();

        //get Bean by class type & no casting needed
//        OrderService order2 = context.getBean("orderService", OrderService.class);
//        order2.placeOrder();

//        PaymentService payment = context.getBean("paymentService", PaymentService.class);
//        payment.pay();

        OrderServiceMul order3 = context.getBean("orderServiceMul", OrderServiceMul.class);
        order3.placeOrder();
    }
}
