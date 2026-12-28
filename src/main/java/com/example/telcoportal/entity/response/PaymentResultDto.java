package com.example.telcoportal.entity.response;

import com.example.telcoportal.entity.data.*;
public record PaymentResultDto(String message, String reference, long amount, PaymentMethod method) {}
