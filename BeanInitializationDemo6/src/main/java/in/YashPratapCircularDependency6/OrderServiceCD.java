package in.YashPratapCircularDependency6;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class OrderServiceCD {

    private final PaymentServiceCD payment;

    public OrderServiceCD(@Lazy PaymentServiceCD payment){
        this.payment = payment;
        System.out.println("OrderServiceCD Bean Created");
    }

    public void orderDetails(){
        System.out.println("Order Details");
    }

    public void placeOrder(){
        payment.pay();
        System.out.println("Order Placed");
    }
}
