package ma.fs.accountservice;

import ma.fs.accountservice.entities.AccountType;
import ma.fs.accountservice.entities.BankAccount;
import ma.fs.accountservice.repositories.BankAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
public class AccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(BankAccountRepository bankAccountRepository) {
        return args -> {
            bankAccountRepository.save(BankAccount.builder()
                    .id(UUID.randomUUID().toString())
                    .balance(9500)
                    .createdAt(LocalDateTime.now())
                    .currency("MAD")
                    .type(AccountType.CURRENT_ACCOUNT)
                    .customerId(1L)
                    .build());

            bankAccountRepository.save(BankAccount.builder()
                    .id(UUID.randomUUID().toString())
                    .balance(18000)
                    .createdAt(LocalDateTime.now())
                    .currency("MAD")
                    .type(AccountType.SAVING_ACCOUNT)
                    .customerId(2L)
                    .build());

            bankAccountRepository.save(BankAccount.builder()
                    .id(UUID.randomUUID().toString())
                    .balance(7200)
                    .createdAt(LocalDateTime.now())
                    .currency("EUR")
                    .type(AccountType.CURRENT_ACCOUNT)
                    .customerId(3L)
                    .build());
        };
    }
}