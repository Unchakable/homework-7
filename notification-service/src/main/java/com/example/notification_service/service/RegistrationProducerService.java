package com.example.notification_service.service;

import com.example.notification_service.model.Microservice;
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
public class RegistrationProducerService {

    public static final String MAIL_TOPIC = "t.mail";
    public static final String MICROSERVICE_NAME = "notification-service";
    public static final String REGISTRATION_TOPIC = "t.registration";


    @Autowired
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationStart() throws JsonProcessingException {
        Microservice microservice = new Microservice(MICROSERVICE_NAME, MAIL_TOPIC, true);
        String jsonPayload = objectMapper.writeValueAsString(microservice);
        Message<String> message = MessageBuilder
                .withPayload(jsonPayload)
                .setHeader(KafkaHeaders.TOPIC, REGISTRATION_TOPIC)
                .setHeader("operation", "create")
                .build();
        kafkaTemplate.send(message);
    }

    @PreDestroy
    public void unregisterOnShutdown() throws JsonProcessingException {
        Microservice microservice = new Microservice(MICROSERVICE_NAME, MAIL_TOPIC, true);
        String jsonPayload = objectMapper.writeValueAsString(microservice);
        Message<String> message = MessageBuilder
                .withPayload(jsonPayload)
                .setHeader(KafkaHeaders.TOPIC, REGISTRATION_TOPIC)
                .setHeader("operation", "create")
                .build();
        kafkaTemplate.send(message);
    }

}
