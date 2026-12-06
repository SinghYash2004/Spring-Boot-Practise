package in.YashPratapStrikes.payment;

public class UPIPaymentService implements PaymentServiceMul{
    @Override
    public void pay() {
        System.out.println("Paying via UPI");
    }
}
