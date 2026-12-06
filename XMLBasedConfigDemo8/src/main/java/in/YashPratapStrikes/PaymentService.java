package in.YashPratapStrikes;

public class PaymentService {

    private final String providerName;
    private final int retryCount;

    //constructor parameter passing in XML demo here
    public PaymentService(String providerName, int retryCount) {
        this.providerName = providerName;
        this.retryCount = retryCount;
    }

    public void pay(){
        System.out.println("Payment Successful " + "on " + providerName + " with "+
                retryCount + " counts.");
    }
}
