package com.nttdata.bootcamp.accountservice.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "accounts")
public class Account {
    @Id
    private String id;

    @Indexed(unique = true)
    private String accountNumber;

    private String customerId;
    private AccountType type;

    private BigDecimal balance;
    private String currency;   // "PEN", "USD", etc.
    private String status;     // "ACTIVE","BLOCKED","CLOSED"

    private Instant createdAt;
    private Instant updatedAt;
}