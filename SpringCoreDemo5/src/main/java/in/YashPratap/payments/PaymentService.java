package in.YashPratap.payments;

import org.springframework.stereotype.Component;

@Component // iska koi matlab nahi hai kyuki hum interface ka object bana hi nhi sakte
public interface PaymentService {

    public void pay();
}
