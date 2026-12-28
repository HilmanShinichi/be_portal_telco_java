package com.example.telcoportal.controller;

import com.example.telcoportal.entity.request.*;
import com.example.telcoportal.entity.response.*;
import java.util.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.example.telcoportal.service.*;
@RestController
@RequestMapping("/api/v1/profile")
public class ProfileController {
    private final ProfileService service;
    public ProfileController(ProfileService service) { this.service=service; }

    @GetMapping public ApiResponse<ProfileDto> profile() { return ApiResponse.ok("Get data profile success",service.profile()); }
    @PatchMapping public ApiResponse<ProfileDto> update(@RequestBody ProfileRequest dto) { return ApiResponse.ok("Update profile success",service.update(dto)); }
    @PatchMapping("/identity") public ApiResponse<ProfileDto> identity(@RequestBody IdentityRequest dto) { return ApiResponse.ok("Update identity success",service.identity(dto)); }
    @GetMapping("/family") public ApiResponse<FamilyDto> family() { return ApiResponse.ok("Get data family quota success",service.family()); }
    @PostMapping("/family") @ResponseStatus(HttpStatus.CREATED) public ApiResponse<FamilyDto> add(@RequestBody FamilyRequest dto) { return ApiResponse.ok("Add family member success",service.add(dto)); }
    @PatchMapping("/family/{id}") public ApiResponse<FamilyDto> allocation(@PathVariable String id,@RequestBody AllocationRequest dto) { return ApiResponse.ok("Update family allocation success",service.allocations(List.of(new AllocationRequest(id,dto.allocationGb())))); }
    @PatchMapping("/family/allocations") public ApiResponse<FamilyDto> allocations(@RequestBody AllocationsRequest dto) { return ApiResponse.ok("Update family allocations success",service.allocations(dto.allocations())); }

}
