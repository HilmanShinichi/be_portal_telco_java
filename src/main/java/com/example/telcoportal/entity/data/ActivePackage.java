package com.example.telcoportal.entity.data;

public record ActivePackage(String packageId, String name, int quotaGb, double quotaLeftGb, int validityDays) {}
