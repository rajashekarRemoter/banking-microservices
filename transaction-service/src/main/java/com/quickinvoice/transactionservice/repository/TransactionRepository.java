package com.quickinvoice.transactionservice.repository;

import com.quickinvoice.transactionservice.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findTop20ByFromAccountIdOrToAccountIdOrderByCreatedAtDesc(
            Long fromAccountId,
            Long toAccountId
    );

    boolean existsByIdempotencyKey(String idempotencyKey);

    Optional<Transaction> findByIdempotencyKey(String idempotencyKey);
}