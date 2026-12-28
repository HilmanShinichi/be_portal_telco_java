package com.example.telcoportal.entity.response;

import com.example.telcoportal.entity.data.*;
public record TransactionDto(String id, String title, long amount, TransactionType type, TransactionStatus status, String createdAt) {}
