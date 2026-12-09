package in.YashPratapStrikes.TransactionsDemo33.service;

import in.YashPratapStrikes.TransactionsDemo33.entity.Account;
import in.YashPratapStrikes.TransactionsDemo33.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void createAccount(Account account){
        accountRepository.save(account);
    }
}
