package com.example.service_discovery.listener;

import com.example.service_discovery.model.Microservice;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class RegistrationListener {

    @Autowired
    ObjectMapper objectMapper;

    public static final String REGISTRATION_TOPIC = "t.registration";
    public static Map<String, Microservice> microserviceMap = new HashMap<>();

    @KafkaListener(topics = REGISTRATION_TOPIC, groupId = "my-application")
    public void registration(@Payload String payload) throws JsonProcessingException {
        Microservice microservice = objectMapper.readValue(payload, Microservice.class);
        microserviceMap.put(microservice.getName(), microservice);
    }
}
