package com.example.gatewayAPI.listener;

import com.example.gatewayAPI.model.Microservice;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Service;

@Service
public class TestListener {

    @Autowired
    ObjectMapper objectMapper;
    public static final String GATEWAY_TOPIC = "t.gateway";
    public static final String MICROSERVICE_NAME = "gateway-API";
    public static final String REGISTRATION_TOPIC = "t.registration";

    @KafkaListener(topics = GATEWAY_TOPIC, groupId = "my_group")
    @SendTo
    public String registration(@Header("operation") String operation) throws JsonProcessingException {
        if (operation.equals("test"))
            return objectMapper.writeValueAsString(new Microservice(MICROSERVICE_NAME, GATEWAY_TOPIC, true));
        return null;
    }
}
