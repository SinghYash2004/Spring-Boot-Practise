package in.YashPratapStrikes.SpringBootCoreDemo10;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;


@Component
// @Component Spring ko batata hai ki is class ka object (bean)
// Spring Container khud create aur manage karega.
public class DemoRunner implements ApplicationRunner {

    // PaymentGateway ka object Spring Constructor Injection ke through provide karega.
    private final PaymentGateway payment;

    // Constructor Injection:
    // Spring PaymentGateway ka bean is constructor mein pass karega.
    public DemoRunner(PaymentGateway payment) {
        this.payment = payment;
    }

    // ApplicationRunner ka run() method override kar rahe hain.
    // Spring Boot application start hone ke baad ye method automatically execute hota hai.
    @Override
    public void run(ApplicationArguments args) throws Exception {

        // PaymentGateway ke paymentDetails() method ko call kar rahe hain.
        // Is example mein application start hote hi payment details
        // se related logic execute hoga.
        payment.paymentDetails();
    }
}

/*
run() ko Spring Boot startup ke time automatically call karta hai; tumhe ise manually call karne ki zaroorat nahi hoti.
ApplicationArguments args mein application start karte waqt diye gaye command-line arguments available hote hain.
throws Exception ka matlab hai ki method se aane wali checked exceptions ko caller handle kar sakta hai.
payment.paymentDetails() tumhare PaymentGateway bean ka method execute karta hai.
 */

