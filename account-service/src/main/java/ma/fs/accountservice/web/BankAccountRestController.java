package ma.fs.accountservice.web;

import ma.fs.accountservice.entities.BankAccount;
import ma.fs.accountservice.feign.CustomerRestClient;
import ma.fs.accountservice.repositories.BankAccountRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BankAccountRestController {

    private final BankAccountRepository bankAccountRepository;
    private final CustomerRestClient customerRestClient;

    public BankAccountRestController(BankAccountRepository bankAccountRepository,
                                     CustomerRestClient customerRestClient) {
        this.bankAccountRepository = bankAccountRepository;
        this.customerRestClient = customerRestClient;
    }

    @GetMapping("/accounts")
    public List<BankAccount> accounts() {
        List<BankAccount> accounts = bankAccountRepository.findAll();
        accounts.forEach(account -> {
            account.setCustomer(customerRestClient.findCustomerById(account.getCustomerId()));
        });
        return accounts;
    }

    @GetMapping("/accounts/{id}")
    public BankAccount accountById(@PathVariable String id) {
        BankAccount account = bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setCustomer(customerRestClient.findCustomerById(account.getCustomerId()));
        return account;
    }

    @PostMapping("/accounts")
    public BankAccount saveAccount(@RequestBody BankAccount account) {
        return bankAccountRepository.save(account);
    }

    @DeleteMapping("/accounts/{id}")
    public void deleteAccount(@PathVariable String id) {
        bankAccountRepository.deleteById(id);
    }
}