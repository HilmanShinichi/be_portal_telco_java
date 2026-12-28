package com.example.telcoportal.entity.response;

import java.util.List;
import com.example.telcoportal.entity.data.*;
public record FamilyDto(int totalGb, List<FamilyMember> members) {}
