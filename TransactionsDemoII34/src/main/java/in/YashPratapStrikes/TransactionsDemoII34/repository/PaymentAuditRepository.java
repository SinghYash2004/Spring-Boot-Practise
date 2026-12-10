package in.YashPratapStrikes.TransactionsDemoII34.repository;

import in.YashPratapStrikes.TransactionsDemoII34.model.PaymentAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentAuditRepository extends JpaRepository<PaymentAudit, Long> {
}
