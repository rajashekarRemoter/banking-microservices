package com.quickinvoice.transactionservice.controller;

import com.quickinvoice.transactionservice.entity.Transaction;
import com.quickinvoice.transactionservice.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionRepository repo;

    @PostMapping("/transfer")
    public Transaction transfer(@RequestBody Transaction tx){

        // 1️⃣ Check if already processed
        if (repo.existsByIdempotencyKey(tx.getIdempotencyKey())) {
            return repo.findByIdempotencyKey(tx.getIdempotencyKey())
                    .orElseThrow(() -> new RuntimeException("Transaction not found"));
        }

        // 2️⃣ Mark as transfer
        tx.setTransactionType("TRANSFER");

        // 3️⃣ Save idempotency key (already coming from request)
        return repo.save(tx);
    }

    @GetMapping("/account/{accountId}")
    public List<Transaction> history(@PathVariable Long accountId){
        return repo.findTop20ByFromAccountIdOrToAccountIdOrderByCreatedAtDesc(
                accountId,
                accountId
        );
    }
}