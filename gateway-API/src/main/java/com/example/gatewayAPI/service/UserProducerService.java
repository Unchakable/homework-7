package com.example.gatewayAPI.service;

import com.example.gatewayAPI.model.dto.UserRequestDTO;
import com.example.gatewayAPI.model.dto.UserResponseDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.requestreply.ReplyingKafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;


@Service
@RequiredArgsConstructor
public class UserProducerService {

    public static final String USER_TOPIC = "t.user"; //Topic

    @Autowired
    private final ReplyingKafkaTemplate<String, Object, Object> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public ResponseEntity<?> createUser(UserRequestDTO userDTO) throws JsonProcessingException {
        String jsonPayload = objectMapper.writeValueAsString(userDTO);
        Message<String> message = MessageBuilder
                .withPayload(jsonPayload)
                .setHeader(KafkaHeaders.TOPIC, USER_TOPIC)
                .setHeader("operation", "create")
                .build();
        try {
            var result = kafkaTemplate.sendAndReceive(message).get(30, TimeUnit.SECONDS);
            String response = (String) result.getPayload();
            UserResponseDTO userResponseDTO = objectMapper.readValue(response, UserResponseDTO.class);
            return ResponseEntity.status(HttpStatus.CREATED).body(userResponseDTO);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    public ResponseEntity<?> getUserById(int id) throws JsonProcessingException {
        String jsonPayload = objectMapper.writeValueAsString(id);
        Message<String> message = MessageBuilder
                .withPayload(jsonPayload)
                .setHeader(KafkaHeaders.TOPIC, USER_TOPIC)
                .setHeader("operation", "getById")
                .build();

        try {
            var result = kafkaTemplate.sendAndReceive(message).get(30, TimeUnit.SECONDS);
            String response = (String) result.getPayload();
            UserResponseDTO userResponseDTO = objectMapper.readValue(response, UserResponseDTO.class);
            return ResponseEntity.status(HttpStatus.FOUND).body(userResponseDTO);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    public ResponseEntity<?> getAllUsers() {
        Message<String> message = MessageBuilder
                .withPayload("getAll")
                .setHeader(KafkaHeaders.TOPIC, USER_TOPIC)
                .setHeader("operation", "getAll")
                .build();
        try {
            var result = kafkaTemplate.sendAndReceive(message).get(30, TimeUnit.SECONDS);
            String response = (String) result.getPayload();
            Object[] userResponseDTOList = objectMapper.readValue(response, Object[].class);
            return ResponseEntity.status(HttpStatus.FOUND).body(Arrays.asList(userResponseDTOList));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    public ResponseEntity<?> updateUser(int id, UserRequestDTO userRequestDTO) throws JsonProcessingException {
        Map<String, Object> updateDataMap = new HashMap<>();
        updateDataMap.put("id", id);
        updateDataMap.put("userRequestDTO", userRequestDTO);
        String jsonMap = objectMapper.writeValueAsString(updateDataMap);
        Message<String> message = MessageBuilder
                .withPayload(jsonMap)
                .setHeader(KafkaHeaders.TOPIC, USER_TOPIC)
                .setHeader("operation", "update")
                .build();

        try {
            var result = kafkaTemplate.sendAndReceive(message).get(30, TimeUnit.SECONDS);
            String response = (String) result.getPayload();
            UserResponseDTO userResponseDTO = objectMapper.readValue(response, UserResponseDTO.class);
            return ResponseEntity.status(HttpStatus.OK).body(userResponseDTO);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    public ResponseEntity<?> deleteUserById(int id) throws JsonProcessingException {
        String jsonPayload = objectMapper.writeValueAsString(id);
        Message<String> message = MessageBuilder
                .withPayload(jsonPayload)
                .setHeader(KafkaHeaders.TOPIC, USER_TOPIC)
                .setHeader("operation", "deleteById")
                .build();

        try {
            var result = kafkaTemplate.sendAndReceive(message).get(30, TimeUnit.SECONDS);
            String response = (String) result.getPayload();
            UserResponseDTO userResponseDTO = objectMapper.readValue(response, UserResponseDTO.class);
            return ResponseEntity.status(HttpStatus.OK).body(userResponseDTO);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    public ResponseEntity<?> deleteAllUsers() {
        Message<String> message = MessageBuilder
                .withPayload("deleteAll")
                .setHeader(KafkaHeaders.TOPIC, USER_TOPIC)
                .setHeader("operation", "deleteAll")
                .build();

        try {
            var result = kafkaTemplate.sendAndReceive(message).get(30, TimeUnit.SECONDS);
            String response = (String) result.getPayload();
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
