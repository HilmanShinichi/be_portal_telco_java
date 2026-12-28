package com.example.telcoportal.controller;

import com.example.telcoportal.entity.response.*;
import com.example.telcoportal.entity.data.ErrorCode;
import com.example.telcoportal.exception.PortalException;
import com.example.telcoportal.service.interfaces.CustomerService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api/v1/dashboard")
public class CustomerController {
    private final CustomerService service;
    public CustomerController(CustomerService service) { this.service = service; }
    @GetMapping("/msisdn")
    public ResponseEntity<ApiResponse<List<Map<String,String>>>> getMsisdnList() {
        var data = service.getCustomers().stream().map(c -> Map.of("msisdn",c.msisdn(),"label",c.label(),"type",c.type())).toList();
        return ResponseEntity.ok(ApiResponse.ok("Get data msisdn success",data));
    }
    @GetMapping("/usage")
    public ResponseEntity<ApiResponse<CustomerDto>> getUsage(@RequestParam String msisdn) {
        // Hari kedua: Optional -> sukses atau error. Jangan gunakan get() tanpa cek.
        CustomerDto customer = service.cariCustomer(msisdn)
            .orElseThrow(() -> new PortalException(ErrorCode.CUSTOMER_TIDAK_DITEMUKAN));
        return ResponseEntity.ok(ApiResponse.ok("Get data kuota success",customer));
    }
}
