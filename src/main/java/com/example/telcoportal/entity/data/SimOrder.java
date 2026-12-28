package com.example.telcoportal.entity.data;

public record SimOrder(String orderId, String type, String msisdn, long total, String resi, String paymentMethod) {}
