package com.example.telcoportal.controller;

import com.example.telcoportal.entity.response.*;
import java.util.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.example.telcoportal.service.*;
@RestController
@RequestMapping("/api/v1/packages")
public class PackageController {
    private final PackageService service;
    public PackageController(PackageService service) { this.service=service; }

    @GetMapping public ApiResponse<List<PackageDto>> list() { return ApiResponse.ok("Get data packages success",service.list()); }
    @PatchMapping("/{id}/favorite") public ApiResponse<Map<String,Boolean>> favorite(@PathVariable String id) { return ApiResponse.ok("Update favorite package success",service.favorite(id)); }
    @PostMapping("/{id}/purchases") @ResponseStatus(HttpStatus.CREATED) public ApiResponse<PurchaseDto> purchase(@PathVariable String id) { return ApiResponse.ok("Create package purchase success",service.create(id)); }
    @GetMapping("/purchases/{reference}") public ApiResponse<PurchaseDto> status(@PathVariable String reference) { return ApiResponse.ok("Get package purchase status success",service.status(reference)); }

}
