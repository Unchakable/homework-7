package com.example.userServise.exception;

public class KafkaTimeoutException extends RuntimeException {
    public KafkaTimeoutException(String message) {
        super(message);
    }
}
