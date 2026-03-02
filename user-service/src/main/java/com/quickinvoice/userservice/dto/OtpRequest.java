package com.quickinvoice.userservice.dto;

import lombok.Data;

@Data
public class OtpRequest {
    private String username;
    private String otp;
}