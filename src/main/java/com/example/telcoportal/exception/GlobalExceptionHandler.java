package com.example.telcoportal.exception;

import com.example.telcoportal.entity.data.ErrorCode;
import com.example.telcoportal.entity.response.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.slf4j.LoggerFactory;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // Pertahankan status/message/data milik UI, tambahkan kode/pesan materi hari kedua.
    @ExceptionHandler(PortalException.class)
    public ResponseEntity<Map<String,Object>> handlePortal(PortalException e) {
        return response(e.getCode().getStatus(), e.getCode().name(), e.getCode().getPesan());
    }
    @ExceptionHandler({HttpMessageNotReadableException.class, MissingServletRequestParameterException.class})
    public ResponseEntity<Map<String,Object>> badRequest(Exception e) {
        return response(400, "DATA_TIDAK_VALID", ErrorCode.DATA_TIDAK_VALID.getPesan());
    }
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Map<String,Object>> missing(Exception e) {
        return response(404, "ENDPOINT_TIDAK_DITEMUKAN", "Endpoint tidak ditemukan.");
    }
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String,Object>> method(Exception e) {
        return response(405, "METHOD_TIDAK_DIDUKUNG", "Method tidak didukung.");
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> unexpected(Exception e) {
        LoggerFactory.getLogger(getClass()).error("Unexpected portal error: {}", e.getClass().getSimpleName());
        return response(500, "INTERNAL_ERROR", ErrorCode.INTERNAL_ERROR.getPesan());
    }
    private ResponseEntity<Map<String,Object>> response(int status, String code, String message) {
        ErrorResponse error = new ErrorResponse(code, message);
        Map<String,Object> body = new LinkedHashMap<>();
        body.put("status", "failed");
        body.put("message", error.pesan());
        body.put("data", null);
        body.put("kode", error.kode());
        body.put("pesan", error.pesan());
        return ResponseEntity.status(status).body(body);
    }
}
