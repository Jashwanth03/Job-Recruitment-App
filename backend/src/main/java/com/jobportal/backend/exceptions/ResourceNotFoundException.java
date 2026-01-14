package com.jobportal.backend.exceptions;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String Message) {
        super(Message);
    }
}
