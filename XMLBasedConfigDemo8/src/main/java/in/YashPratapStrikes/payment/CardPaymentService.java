package in.YashPratapStrikes.payment;

public class CardPaymentService implements PaymentServiceMul {

    @Override
    public void pay() {
        System.out.println("Paying Via Card");
    }
}
