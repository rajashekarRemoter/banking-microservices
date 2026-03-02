package com.quickinvoice.transactionservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Transaction {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String idempotencyKey;

    private Long fromAccountId;
    private Long toAccountId;

    private BigDecimal amount;

    private String transactionType;

    @CreationTimestamp
    private LocalDateTime createdAt;
}