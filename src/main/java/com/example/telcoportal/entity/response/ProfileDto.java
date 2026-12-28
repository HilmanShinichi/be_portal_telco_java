package com.example.telcoportal.entity.response;

public record ProfileDto(String name, String email, String msisdn, String nikMasked, boolean nikVerified) {}
