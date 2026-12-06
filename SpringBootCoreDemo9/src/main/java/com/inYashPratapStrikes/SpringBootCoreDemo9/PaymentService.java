package com.inYashPratapStrikes.SpringBootCoreDemo9;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    public void pay(){
        System.out.println("Payment Done");
    }
}
