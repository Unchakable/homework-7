package com.example.gatewayAPI.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailProducerService {


    public static final String MAIL_TOPIC = "t.mail";

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendMassageCreateUser(String email){
        Message<String> message = MessageBuilder
                .withPayload(email)
                .setHeader(KafkaHeaders.TOPIC, MAIL_TOPIC)
                .setHeader("operation", "createUser")
                .build();
        kafkaTemplate.send(message);

    }

    public void sendMassageDeleteUser(String email){
        Message<String> message = MessageBuilder
                .withPayload(email)
                .setHeader(KafkaHeaders.TOPIC, MAIL_TOPIC)
                .setHeader("operation", "deleteUser")
                .build();

    }
}
