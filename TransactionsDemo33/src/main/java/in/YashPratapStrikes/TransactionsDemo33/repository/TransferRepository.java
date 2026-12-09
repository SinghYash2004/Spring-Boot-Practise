package in.YashPratapStrikes.TransactionsDemo33.repository;

import in.YashPratapStrikes.TransactionsDemo33.entity.TransferRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransferRepository extends
        JpaRepository<TransferRecord, Long> {
}
