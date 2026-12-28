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
    @ExceptionHandler(PortalException.class)
    public ResponseEntity<Map<String,Object>> handlePortal(PortalException e) {
        return response(e.getCode().getStatus(), e.getCode().getCode(), e.getCode().getMessage());
    }
    @ExceptionHandler({HttpMessageNotReadableException.class, MissingServletRequestParameterException.class})
    public ResponseEntity<Map<String,Object>> badRequest(Exception e) {
        return response(ErrorCode.DATA_TIDAK_VALID.getStatus(), ErrorCode.DATA_TIDAK_VALID.getCode(),
                ErrorCode.DATA_TIDAK_VALID.getMessage());
    }
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Map<String,Object>> missing(Exception e) {
        return response(404, "ENDPOINT_NOT_FOUND", "Endpoint not found.");
    }
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String,Object>> method(Exception e) {
        return response(405, "METHOD_NOT_ALLOWED", "HTTP method not allowed.");
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> unexpected(Exception e) {
        LoggerFactory.getLogger(getClass()).error("Unexpected portal error: {}", e.getClass().getSimpleName());
        return response(500, "INTERNAL_ERROR", ErrorCode.INTERNAL_ERROR.getMessage());
    }
    private ResponseEntity<Map<String,Object>> response(int status, String code, String message) {
        ErrorResponse error = new ErrorResponse(code, message);
        Map<String,Object> body = new LinkedHashMap<>();
        body.put("status", "failed");
        body.put("message", error.message());
        body.put("data", null);
        body.put("kode", error.kode());
        return ResponseEntity.status(status).body(body);
    }
}
