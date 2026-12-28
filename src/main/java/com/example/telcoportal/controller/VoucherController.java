package com.example.telcoportal.controller;

import com.example.telcoportal.entity.request.*;
import com.example.telcoportal.entity.response.*;
import org.springframework.web.bind.annotation.*;
import com.example.telcoportal.service.*;
@RestController
@RequestMapping("/api/v1/vouchers")
public class VoucherController {
    private final VoucherService service;
    public VoucherController(VoucherService service) { this.service=service; }

    @PostMapping("/redeem") public ApiResponse<VoucherResponseDto> redeem(@RequestBody VoucherRequest dto) { return ApiResponse.ok("Redeem voucher success",service.redeem(dto)); }

}
