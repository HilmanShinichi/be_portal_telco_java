package com.example.telcoportal.controller;

import com.example.telcoportal.entity.response.ApiResponse;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/api/v1")
public class AppController {
    @GetMapping public ApiResponse<Map<String,String>> info() {
        return ApiResponse.ok("Get info API success",Map.of("name","Portal Telco Self-Care API","version","1.0.0","basePath","/api/v1","status","ok"));
    }
}
