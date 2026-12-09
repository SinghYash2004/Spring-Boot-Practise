package in.YashPratapStrikes.TransactionsDemo33.controller;

import in.YashPratapStrikes.TransactionsDemo33.entity.TransferRecord;
import in.YashPratapStrikes.TransactionsDemo33.service.TransferService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transfer")
public class TransferController {

    private TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping
    public ResponseEntity<String> createTransfer
            (@RequestBody TransferRecord record) throws Throwable {
        transferService.transfer(record.getFromAccountId(),
                record.getToAccountId(),
                record.getAmount());
        return ResponseEntity.ok("Transfer Record Created");
    }
}
