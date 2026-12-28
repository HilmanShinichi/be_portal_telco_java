package com.example.telcoportal.controller;

import com.example.telcoportal.entity.request.*;
import com.example.telcoportal.entity.response.*;
import com.example.telcoportal.exception.PortalException;
import java.util.*;
import static com.example.telcoportal.entity.data.ErrorCode.*;
import org.springframework.web.bind.annotation.*;
import com.example.telcoportal.service.AuthService;
import jakarta.servlet.http.*;
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService service;
    public AuthController(AuthService service) { this.service=service; }
    @PostMapping("/login") public ApiResponse<Map<String,String>> login(@RequestBody LoginRequest dto,HttpServletRequest req) {
        var result=service.login(dto);
        HttpSession old=req.getSession(false);
        if(old!=null) old.invalidate();
        req.getSession(true).setAttribute("msisdn",result.get("msisdn"));
        return ApiResponse.ok("Login success",result);
    }
    @GetMapping("/session") public ApiResponse<Map<String,String>> session(HttpServletRequest req) {
        HttpSession session=req.getSession(false);
        if(session==null) throw new PortalException(SESI_TIDAK_VALID);
        return ApiResponse.ok("Session retrieved",service.session((String)session.getAttribute("msisdn")));
    }
    @PostMapping("/logout") public ApiResponse<Map<String,String>> logout(HttpServletRequest req,HttpServletResponse res) {
        HttpSession session=req.getSession(false);
        if(session!=null) session.invalidate();
        res.addHeader("Set-Cookie","telco_session=; Max-Age=0; Path=/; HttpOnly; SameSite=Lax");
        return ApiResponse.ok("Logout success",Map.of("message","Berhasil keluar."));
    }
    @PostMapping("/register") public ApiResponse<Map<String,String>> register(@RequestBody LoginRequest dto) { return ApiResponse.ok("Register success",service.register(dto)); }
    @PostMapping("/otp/request") public ApiResponse<Map<String,String>> otp(@RequestBody OtpRequest dto) { return ApiResponse.ok("Request OTP success",service.otp(dto)); }
    @PostMapping("/verify-otp") public ApiResponse<Map<String,String>> verify(@RequestBody OtpRequest dto) { return ApiResponse.ok("Verify OTP success",service.verify(dto)); }
}
