package com.example.notification_service.listener;

import com.example.notification_service.model.Microservice;
import com.example.notification_service.service.EmailService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MailListener {

    @Autowired
    ObjectMapper objectMapper;

    public static final String MAIL_USER_TOPIC = "t.mail";
    public static final String MICROSERVICE_NAME = "notification-service";
    private final EmailService emailService;

    @KafkaListener(topics = MAIL_USER_TOPIC)
    @SendTo
    public String handleUserMessage(
            @Payload String email,
            @Header("operation") String operation) throws JsonProcessingException {

        if ("create".equals(operation)) emailService.sendUserCreateMessage(email);
        if ("delete".equals(operation)) emailService.sendDeleteMessage(email);
        if ("test".equals(operation)) return objectMapper.writeValueAsString(new Microservice(MICROSERVICE_NAME, MAIL_USER_TOPIC, true));
        return null;
    }
}

