package in.YashPratapCircularDependency6;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

//    @Autowired
//    private OrderService orderservice;

//    public PaymentService(OrderService orderservice){
//        this.orderservice = orderservice;
//    }

    public void pay(){
        System.out.println("Payment Successful!");
    }
}
