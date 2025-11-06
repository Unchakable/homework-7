package com.example.service_discovery.exception;

public class KafkaTimeoutException extends RuntimeException {
    public KafkaTimeoutException(String message) {
        super(message);
    }
}
