package com.example.notification_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(JsonProcessingException.class)
    @ResponseStatus(BAD_REQUEST)
    public JsonProcessingException handleThrowable(JsonProcessingException e) {
        return new JsonProcessingException(e.getMessage());
    }

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(BAD_REQUEST)
    public ErrorResponseDto handleThrowable(NotFoundException e) {
        return new ErrorResponseDto(BAD_REQUEST.value(), e.getMessage(), null);
    }

    @ExceptionHandler(KafkaTimeoutException.class)
    @ResponseStatus(HttpStatus.REQUEST_TIMEOUT)
    public ErrorResponseDto handleKafkaTimeoutException(KafkaTimeoutException e) {
        return new ErrorResponseDto(HttpStatus.REQUEST_TIMEOUT.value(), e.getMessage(), null);
    }

    @ExceptionHandler(KafkaProcessingException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public ErrorResponseDto handleKafkaProcessingException(KafkaProcessingException e) {
        return new ErrorResponseDto(HttpStatus.SERVICE_UNAVAILABLE.value(), e.getMessage(), null);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({
        MethodArgumentNotValidException.class
    })
    public ErrorResponseDto badRequestsException(MethodArgumentNotValidException e) {
        Map<String, Object> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return new ErrorResponseDto(BAD_REQUEST.value(), "Validation errors", errors);
    }

    @ExceptionHandler(Throwable.class)
    @ResponseStatus(INTERNAL_SERVER_ERROR)
    public ErrorResponseDto handleThrowable(Throwable e) {
        return new ErrorResponseDto(INTERNAL_SERVER_ERROR.value(), e.getMessage(), null);
    }
}
