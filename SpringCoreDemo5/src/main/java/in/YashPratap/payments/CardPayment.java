package in.YashPratap.payments;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class CardPayment implements PaymentService{

    @Override
    public void pay() {
        System.out.println("Card Payment Received!");
    }
}
