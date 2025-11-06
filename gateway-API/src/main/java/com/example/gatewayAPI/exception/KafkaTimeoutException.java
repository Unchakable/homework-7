package com.example.gatewayAPI.exception;

public class KafkaTimeoutException extends RuntimeException {
    public KafkaTimeoutException(String message) {
        super(message);
    }
}
