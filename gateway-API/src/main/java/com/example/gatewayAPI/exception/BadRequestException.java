package com.example.gatewayAPI.exception;

import java.util.Map;

public class BadRequestException extends RuntimeException{
    public BadRequestException(String message) {
        super(message);
    }
}
