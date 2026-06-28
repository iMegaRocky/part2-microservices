package ma.fs.accountservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.fs.accountservice.model.Customer;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccount {

    @Id
    private String id;

    private double balance;

    private LocalDateTime createdAt;

    private String currency;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    private Long customerId;

    @Transient
    private Customer customer;
}