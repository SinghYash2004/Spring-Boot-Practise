package in.YashPratapStrikes.TransactionsDemo33.service;

import in.YashPratapStrikes.TransactionsDemo33.entity.Account;
import in.YashPratapStrikes.TransactionsDemo33.entity.TransferRecord;
import in.YashPratapStrikes.TransactionsDemo33.repository.AccountRepository;
import in.YashPratapStrikes.TransactionsDemo33.repository.TransferRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class TransferService {

    private AccountRepository accountRepository;
    private TransferRepository transferRepository;

    public TransferService(AccountRepository accountRepository,
                           TransferRepository transferRepository) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
    }


    @Transactional
    public void transfer(Long fromAccountId,
                         Long toAccountId,
                         BigDecimal amount) throws Throwable{

        Account fromAccount = accountRepository.findById(fromAccountId).
                orElseThrow(() -> new RuntimeException("User Not Found."));

        Account toAccount = accountRepository.findById(toAccountId).
                orElseThrow(() -> new RuntimeException("User Not Found."));

        fromAccount.debitAmount(amount);
        toAccount.creditAmount(amount);

        TransferRecord transferDetails = new TransferRecord(
                fromAccountId, toAccountId, amount, LocalDateTime.now());

        transferRepository.save(transferDetails);
    }
}
