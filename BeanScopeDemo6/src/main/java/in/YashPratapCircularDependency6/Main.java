package in.YashPratapCircularDependency6;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order1 = context.getBean(OrderService.class);
        OrderService order2 = context.getBean(OrderService.class);
        System.out.println(order1 == order2);
        // singleton -> true
        // prototype -> false

        OrderService2 orderS1 =
                (OrderService2) context.getBean("getOrder1");

        OrderService2 orderS2 =
                (OrderService2) context.getBean("getOrder2");
        // aab since same class ki 2 beans banayi hai alag alag isiliye aab unke 2 alag-alag objects bhi banenge
        System.out.println(orderS1 == orderS2);

        UserCount count1 = context.getBean(UserCount.class);
        UserCount count2 = context.getBean(UserCount.class);
        UserCount count3 = context.getBean(UserCount.class);
        UserCount count4 = context.getBean(UserCount.class);
        UserCount count5 = context.getBean(UserCount.class);
        //yaha 5 baar use hui hai isiliye 5 alag-alag objects create honge container mein kyuki iss class ka scope "prototype" hai
    }
}
