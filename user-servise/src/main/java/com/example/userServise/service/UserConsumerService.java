package com.example.userServise.service;

import com.example.userServise.model.Microservice;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.Map;


@Service
public class UserConsumerService {

    public static final String USER_TOPIC = "t.user";
    public static final String MICROSERVICE_NAME = "user-service";

    @Autowired
    UserService userService;
    @Autowired
    ObjectMapper objectMapper;

    @KafkaListener(topics = "t.user")
    @SendTo
    public Object handleUserOperation(@Payload String payload, @Header("operation") String operation) {
        try {
            Object result = switch (operation) {
                case "create" -> userService.createUser(payload);
                case "getById" -> userService.getUserById(payload);
                case "getAll" -> userService.getAllUsers();
                case "update" -> userService.updateUser(payload);
                case "deleteById" -> userService.deleteUserById(payload);
                case "deleteAll" -> userService.deleteAllUsers();
                case "test" -> new Microservice(MICROSERVICE_NAME, USER_TOPIC, true);
                default -> throw new IllegalArgumentException("Unknown operation: " + operation);
            };

            return MessageBuilder.withPayload(objectMapper.writeValueAsString(result)).build();
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("statusCode", 500);
            errorResponse.put("body", "Error: " + e.getMessage());
            try {
                return objectMapper.writeValueAsString(errorResponse);
            } catch (JsonProcessingException ex) {
                return "{\"statusCode\":500,\"body\":\"Serialization error\"}";
            }
        }
    }
}