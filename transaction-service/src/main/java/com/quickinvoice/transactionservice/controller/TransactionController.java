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
        tx.setTransactionType("TRANSFER");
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