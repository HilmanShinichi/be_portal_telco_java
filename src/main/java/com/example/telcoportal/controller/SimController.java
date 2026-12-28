package com.example.telcoportal.controller;

import com.example.telcoportal.entity.request.*;
import com.example.telcoportal.entity.response.*;
import java.util.*;
import org.springframework.web.bind.annotation.*;
import com.example.telcoportal.service.*;
@RestController
@RequestMapping("/api/v1/sim")
public class SimController {
    private final SimService service;
    public SimController(SimService service) { this.service=service; }

    @GetMapping("/numbers") public ApiResponse<List<Map<String,String>>> numbers() { return ApiResponse.ok("Get data sim numbers success",service.numbers()); }
    @PostMapping("/orders") public ApiResponse<Map<String,Object>> order(@RequestBody SimRequest dto) { return ApiResponse.ok("Create sim order success",service.order(dto)); }
    @GetMapping("/orders/{id}/tracking") public ApiResponse<Map<String,Object>> tracking(@PathVariable String id) { return ApiResponse.ok("Get tracking success",service.tracking(id)); }
    @PostMapping("/orders/{id}/activate") public ApiResponse<Map<String,String>> activate(@PathVariable String id,@RequestBody ActivateRequest dto) { return ApiResponse.ok("Activate sim success",service.activate(id,dto)); }

}
