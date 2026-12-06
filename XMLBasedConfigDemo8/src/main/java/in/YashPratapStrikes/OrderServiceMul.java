package in.YashPratapStrikes;

import in.YashPratapStrikes.payment.PaymentServiceMul;

public class OrderServiceMul {
    private final PaymentServiceMul paymentServiceMul;

    public OrderServiceMul(PaymentServiceMul paymentServiceMul) {
        this.paymentServiceMul = paymentServiceMul;
    }

    public void placeOrder(){
        paymentServiceMul.pay();
        System.out.println("Order Placed");
    }
}
