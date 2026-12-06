package in.YashPratapCircularDependency6;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        /*
         OrderService Bean Created!
         PaymentService Bean Created!
         By Default -> Singleton and Eager*/

        //when we set OrderService as Lazy, then only PaymentService Bean will be created
        //PaymentService Bean Created!

//        OrderService order = context.getBean(OrderService.class);  ////now both the beans will be created
//        System.out.println("Abhi wiring nhi hui hai kyuki method call nhi hau hai!");
//        order.placeOrder();
//        System.out.println("\n");


        //Resolving Circular Dependency
        OrderServiceCD orderService = context.getBean(OrderServiceCD.class);
        orderService.placeOrder();
        /* Final Output->
        OrderService Bean Created!
        OrderServiceCD Bean Created
        PaymentServiceCD Bean Created!
        Payment Successful
        Order Details
        Order Placed

        yaha OrderService ka bean bhi create ho jayega kyuki usse humne @Lazy nhi banaya hai aur PaymentServiceCD ka bean
        tabhi create hua jab uska koi method call hua.
        */
    }
}
