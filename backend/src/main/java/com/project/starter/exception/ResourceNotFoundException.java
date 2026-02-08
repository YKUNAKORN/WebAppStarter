package com.project.starter.exception;

// Exception for cases when required data is not found
public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
