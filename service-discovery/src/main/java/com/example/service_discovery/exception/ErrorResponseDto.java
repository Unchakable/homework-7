package com.example.service_discovery.exception;

import java.util.Map;

public record ErrorResponseDto (
    Integer status,
    String message,
    Map<String, Object> details) {
}