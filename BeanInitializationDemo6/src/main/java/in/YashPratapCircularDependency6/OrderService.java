package in.YashPratapCircularDependency6;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    PaymentService payment;

    @Autowired
    public OrderService(@Lazy PaymentService payment){
        this.payment = payment;
        System.out.println("OrderService Bean Created!");
    }

    public void placeOrder(){
        payment.pay();
        System.out.println("Order Placed");
    }
}
