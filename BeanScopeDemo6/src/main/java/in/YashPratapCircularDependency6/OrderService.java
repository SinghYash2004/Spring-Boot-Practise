package in.YashPratapCircularDependency6;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class OrderService {

    public OrderService(){
        System.out.println("OrderService Bean Created");
    }
    public void placeOrder(){
        System.out.println("Order Placed");
    }
}
