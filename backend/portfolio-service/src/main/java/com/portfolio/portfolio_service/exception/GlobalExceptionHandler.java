package com.portfolio.portfolio_service.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice(basePackages = "com.portfolio.portfolio_service.controller")
@Order(1) // Lower priority - let Swagger handle its own exceptions first
public class GlobalExceptionHandler {
    
    private boolean isSwaggerRequest(HttpServletRequest request) {
        if (request == null) return false;
        String path = request.getRequestURI();
        if (path == null) return false;
        return path.contains("/swagger") || path.contains("/v3/api-docs") || path.contains("/api-docs");
    }
    
    private boolean isSwaggerException(Exception ex) {
        String className = ex.getClass().getName();
        return className.contains("springdoc") || className.contains("swagger") || className.contains("openapi");
    }
    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException ex, HttpServletRequest request) {
        // Skip Swagger endpoints and exceptions
        if (isSwaggerRequest(request) || isSwaggerException(ex)) {
            return null; // Let Swagger handle it
        }
        
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("status", HttpStatus.BAD_REQUEST.value());
        error.put("error", "Bad Request");
        error.put("message", ex.getMessage());
        error.put("exception", ex.getClass().getSimpleName());
        
        ex.printStackTrace();
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(Exception ex, HttpServletRequest request) {
        // Skip Swagger endpoints and exceptions
        if (isSwaggerRequest(request) || isSwaggerException(ex)) {
            return null; // Let Swagger handle it
        }
        
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.put("error", "Internal Server Error");
        error.put("message", ex.getMessage());
        error.put("exception", ex.getClass().getSimpleName());
        
        ex.printStackTrace();
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
