package com.example.gatewayAPI.exception;

import java.util.Map;

public record ErrorResponseDto (
    Integer status,
    String message,
    Map<String, Object> details) {
}