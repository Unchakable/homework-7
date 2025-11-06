package com.example.notification_service.exception;

public class KafkaTimeoutException extends RuntimeException {
    public KafkaTimeoutException(String message) {
        super(message);
    }
}
