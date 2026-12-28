package com.example.telcoportal.entity.response;

import com.example.telcoportal.entity.data.*;
public record PurchaseDto(String reference, String packageId, String packageName, long amount, int quotaGb, int validityDays, PaymentMethod method, PurchaseStatus status, String createdAt, String expiresAt, String qrPayload) {}
