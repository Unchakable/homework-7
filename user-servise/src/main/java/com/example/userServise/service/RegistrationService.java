package com.example.userServise.service;

import com.example.userServise.model.Microservice;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    @Autowired
    private final KafkaTemplate<String, Object> kafkaTemplate;
    @Autowired
    private final ObjectMapper objectMapper;
    public static final String USER_TOPIC = "t.user";
    public static final String MICROSERVICE_NAME = "user-service";

    @EventListener(ApplicationReadyEvent.class)
    public void registerOnStartup() throws JsonProcessingException {

        Microservice microservice = new Microservice(MICROSERVICE_NAME, USER_TOPIC, true);
        String payload = objectMapper.writeValueAsString(microservice);

        Message<String> message = MessageBuilder
                .withPayload(payload)
                .setHeader(KafkaHeaders.TOPIC, "t.registration")
                .build();

        System.out.println(message);
        kafkaTemplate.send(message);
    }
}
