package com.example.telcoportal.entity.request;

import java.util.*;
public record SimRequest(String type, String msisdn, String packageId, Map<String,Object> address, String paymentMethod) {}
