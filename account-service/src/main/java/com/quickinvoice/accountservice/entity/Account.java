package com.quickinvoice.accountservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Account {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    @Column(unique=true)
    private String accountNumber;

    private BigDecimal balance = new BigDecimal("1000.00");

    private String accountType = "SAVINGS";
}