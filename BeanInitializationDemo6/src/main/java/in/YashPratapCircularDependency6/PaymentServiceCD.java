package in.YashPratapCircularDependency6;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class PaymentServiceCD {

    private final OrderServiceCD orderService;

    public PaymentServiceCD(OrderServiceCD orderService){
        this.orderService = orderService;
        System.out.println("PaymentServiceCD Bean Created!");
    }

    public void pay(){
        System.out.println("Payment Successful");
        orderService.orderDetails();
    }
}
