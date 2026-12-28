package com.example.telcoportal.entity.response;

import java.util.List;
import com.example.telcoportal.entity.data.*;
public record CustomerDto(String msisdn, String label, String type, String plan, double quotaTotalGb, double quotaLeftGb, int activeDays, long balance, List<UsagePoint> usage, List<ActivePackage> activePackages) {}
