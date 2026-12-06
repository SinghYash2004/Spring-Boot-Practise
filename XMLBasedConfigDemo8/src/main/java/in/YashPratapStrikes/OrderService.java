package in.YashPratapStrikes;

public class OrderService {

    private PaymentService payment;

    public OrderService(){
        System.out.println("OrderService Bean Created!");
    }

    //for setter injection demo
    public void setPaymentService(PaymentService payment) {
        System.out.println("Setter called for paymentService");
        this.payment = payment;
    }

    public void placeOrder(){
        payment.pay();
        System.out.println("Order Placed!");
    }
}
