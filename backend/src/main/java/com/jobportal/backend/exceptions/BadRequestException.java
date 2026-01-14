package com.jobportal.backend.exceptions;

public class BadRequestException extends RuntimeException{
    public BadRequestException(String Message) {
        super(Message);
    }
}
