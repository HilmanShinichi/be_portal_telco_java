package com.example.telcoportal.entity.request;

import com.example.telcoportal.entity.data.*;
public record PaymentRequest(Long amount, PaymentMethod method) {}
