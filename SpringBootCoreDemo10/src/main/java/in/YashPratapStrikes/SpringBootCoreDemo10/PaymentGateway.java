package in.YashPratapStrikes.SpringBootCoreDemo10;

import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {
    private PaymentProperties paymentProperties;

    public PaymentGateway(PaymentProperties paymentProperties) {
        this.paymentProperties = paymentProperties;
    }

    public String getType(){
        return paymentProperties.getType();
    }

    public int getRetryCount(){
        return paymentProperties.getRetryCount();
    }

    public boolean isEnabled(){
        return paymentProperties.isEnabled();
    }

    public int getTimeout(){
        return paymentProperties.getTimeout();
    }

    public void paymentDetails(){
        System.out.println("Type of Payment Gateway: "+ getType());
        System.out.println("No. of Retry Counts: "+ getRetryCount());
        System.out.println("Whether Payment is Enabled: " +  isEnabled());
        System.out.println("Timeout in milliSeconds: " +  getTimeout());
    }

}

//    @Value("${paymentGateway.type:Stripe}")
//    private String type;
//
//    @Value("${paymentGateway.retryCount:1}")
//    private int retryCount;

//    another method is to supply values in the constructor itself
//    public PaymentGateway(@Value("${paymentGateway.type:Stripe}") String type,
//                          @Value("${paymentGateway.retryCount:1}") int retryCount) {
//        this.type = type;
//        this.retryCount = retryCount;
//    }