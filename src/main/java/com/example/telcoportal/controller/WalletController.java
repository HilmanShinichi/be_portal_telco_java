package com.example.telcoportal.controller;

import com.example.telcoportal.entity.request.*;
import com.example.telcoportal.entity.response.*;
import java.util.*;
import org.springframework.web.bind.annotation.*;
import com.example.telcoportal.service.*;
@RestController
@RequestMapping("/api/v1/wallet")
public class WalletController {
    private final WalletService service;
    public WalletController(WalletService service) { this.service=service; }

    @GetMapping("/balance") public ApiResponse<WalletBalanceDto> balance() { return ApiResponse.ok("Get data balance success",service.balance()); }
    @GetMapping("/transactions") public ApiResponse<List<TransactionDto>> transactions() { return ApiResponse.ok("Get data transactions success",service.transactions()); }
    @PostMapping("/payments") public ApiResponse<PaymentResultDto> payment(@RequestBody PaymentRequest dto) { return ApiResponse.ok("Create payment success",service.payment(dto)); }

}
