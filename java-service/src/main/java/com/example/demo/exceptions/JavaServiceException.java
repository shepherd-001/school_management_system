package com.example.demo.exceptions;

public class JavaServiceException extends RuntimeException {
    public JavaServiceException(String message) {
        super(message);
    }

    public JavaServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
