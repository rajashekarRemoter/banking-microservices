package com.quickinvoice.accountservice.controller;

import com.quickinvoice.accountservice.entity.Account;
import com.quickinvoice.accountservice.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountRepository repo;

    @PostMapping
    public Account create(@RequestBody Account account){

        account.setAccountNumber(
                String.valueOf(ThreadLocalRandom.current()
                        .nextLong(1000000000L,9999999999L)));

        return repo.save(account);
    }

    @GetMapping("/user/{userId}")
    public List<Account> byUser(@PathVariable Long userId){
        return repo.findByUserId(userId);
    }
}