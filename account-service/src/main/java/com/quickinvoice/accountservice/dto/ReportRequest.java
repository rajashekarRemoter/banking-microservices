package com.quickinvoice.accountservice.dto;

import lombok.Data;

@Data
public class ReportRequest {

    private double balance;
    private int transactionCount;

}