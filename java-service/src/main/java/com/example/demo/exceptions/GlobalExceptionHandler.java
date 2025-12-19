package com.example.demo.exceptions;

import com.example.demo.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleAllUncaught(Exception ex, HttpServletRequest request) {
        log.error("Uncaught exception: {}", ex.getMessage(), ex);
        String message = "An unexpected error occurred. Please try again later.";
        return ResponseEntity.internalServerError().body(ApiResponse.error(message, request));
    }

    @ExceptionHandler(JavaServiceException.class)
    public ResponseEntity<ApiResponse<?>> handleJavaServiceException(JavaServiceException ex, HttpServletRequest request) {
        return ResponseEntity.badRequest().body(ApiResponse.error(ex.getMessage(), request));
    }

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleStudentNotFoundException(StudentNotFoundException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.error(ex.getMessage(), request));
    }
}
