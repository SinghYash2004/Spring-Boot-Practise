package in.YashPratapStrikes;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

//        OrderService order = context.getBean(OrderService.class);
//        order.placeOrder();

        //used for demonstrating InitializingBean in CartServie class
//        CartService cart = context.getBean(CartService.class);
//        System.out.println(cart.getValue(1));
//        System.out.println(cart.getValue(5));

        //used for demonstrating initMethod in CartServie4init class
//        CartService4init cart = (CartService4init) context.getBean("myCart");
//        System.out.println(cart.getValue(1));
//        System.out.println(cart.getValue(5));

        CartService cart = context.getBean(CartService.class);
        System.out.println(cart.getValue(1));
        System.out.println(cart.getValue(5));
    }
}
