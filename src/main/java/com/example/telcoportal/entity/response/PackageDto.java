package com.example.telcoportal.entity.response;

public record PackageDto(String id, String name, long price, int quotaGb, int validityDays, String description, boolean isFavorite) {}
