package in.YashPratap;

import in.YashPratap.payments.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private final PaymentService payment;

    @Autowired
    public OrderService(PaymentService payment){
        this.payment = payment;
    }

    public void placeOrder() {
        payment.pay();
        System.out.println("Order Placed");
    }
}
