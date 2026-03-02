package com.quickinvoice.accountservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.quickinvoice.accountservice.dto.ReportRequest;
import com.quickinvoice.accountservice.service.AiReportService;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class ReportController {

    private final AiReportService aiReportService;

    @PostMapping("/ai/report")
    public ResponseEntity<?> generate(@RequestBody ReportRequest request) {

        String summary = "User balance: " + request.getBalance()
                + ", transactions: " + request.getTransactionCount();

        String report = aiReportService.generateReport(summary);

        return ResponseEntity.ok(report);
    }
}