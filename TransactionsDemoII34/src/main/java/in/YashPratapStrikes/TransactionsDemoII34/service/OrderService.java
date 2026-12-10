package in.YashPratapStrikes.TransactionsDemoII34.service;

import in.YashPratapStrikes.TransactionsDemoII34.model.Order;
import in.YashPratapStrikes.TransactionsDemoII34.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private OrderRepository orderRepository;
    private PaymentAuditService paymentAuditService;

    public OrderService(OrderRepository orderRepository, PaymentAuditService paymentAuditService) {
        this.orderRepository = orderRepository;
        this.paymentAuditService = paymentAuditService;
    }

    @Transactional(
            propagation = Propagation.REQUIRED
    )
    public void placeOrder(Order order){
        orderRepository.save(order);
        paymentAuditService.audit(order);

//        try{
//            paymentAuditService.audit(order);
//        } catch (RuntimeException e) {
//            System.out.println("Exception caught: " + e.getMessage());
//        }
    }
}
