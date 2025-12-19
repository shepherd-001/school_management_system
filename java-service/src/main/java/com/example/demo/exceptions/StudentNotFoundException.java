package com.example.demo.exceptions;

public class StudentNotFoundException extends JavaServiceException {
    public StudentNotFoundException(String message) {
        super(message);
    }
}
