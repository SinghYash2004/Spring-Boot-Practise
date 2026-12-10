package in.YashPratapStrikes.TransactionsDemoII34.service;

import in.YashPratapStrikes.TransactionsDemoII34.model.Order;
import in.YashPratapStrikes.TransactionsDemoII34.model.PaymentAudit;
import in.YashPratapStrikes.TransactionsDemoII34.repository.PaymentAuditRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentAuditService {
    private PaymentAuditRepository paymentAuditRepository;

    public PaymentAuditService(PaymentAuditRepository paymentAuditRepository) {
        this.paymentAuditRepository = paymentAuditRepository;
    }

    @Transactional(
            propagation = Propagation.REQUIRED
    )
    public void audit(Order order){
        PaymentAudit paymentAudit = new PaymentAudit();
        paymentAudit.setOrderID(order.getId());
        paymentAudit.setAmount(order.getAmount());
        paymentAudit.setSuccess(true);

        paymentAuditRepository.save(paymentAudit);
        throw new RuntimeException("Error");

//        try {
//            paymentAuditRepository.save(paymentAudit);
//            throw new RuntimeException("Error");
//        } catch (RuntimeException e) {
//            System.out.println("Exception handled");
//        }
    }

}
