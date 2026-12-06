package in.YashPratap.payments;

import org.springframework.stereotype.Component;

@Component("cash")
public class CashPayment implements PaymentService{

    @Override
    public void pay() {
        System.out.println("Cash Payment Successful!");
    }
}
