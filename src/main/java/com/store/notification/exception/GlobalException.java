package com.store.notification.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler({Exception.class})
    public ResponseEntity<Map<String, String>> handleOrderNotFound(Exception ex) {
        Map<String, String> errorResponse = new HashMap<>();
        log.error("{}",ex.getMessage());
        errorResponse.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }
}
