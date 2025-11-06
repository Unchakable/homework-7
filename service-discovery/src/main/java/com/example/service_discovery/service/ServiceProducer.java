package com.example.service_discovery.service;

import com.example.service_discovery.listener.RegistrationListener;
import com.example.service_discovery.model.Microservice;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.requestreply.ReplyingKafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@EnableScheduling
public class ServiceProducer {

    @Autowired
    private final ReplyingKafkaTemplate<String, Object, Object> replyingKafkaTemplate;
    private final ObjectMapper objectMapper;

    @Scheduled(fixedRate = 30000)
    public void healthCheckAllServices() {

        Map<String, Microservice> services = RegistrationListener.microserviceMap;

        if (services.isEmpty()) return;

        for (Map.Entry<String, Microservice> entry : services.entrySet()) {
            String name = entry.getKey();
            Microservice microservice = entry.getValue();
            Message<String> message = MessageBuilder
                    .withPayload("")
                    .setHeader(KafkaHeaders.TOPIC, microservice.getTopic())
                    .setHeader(KafkaHeaders.REPLY_TOPIC, "test-reply-topic")
                    .setHeader("operation", "test")
                    .build();
            try {
                var result = replyingKafkaTemplate.sendAndReceive(message).get(30, TimeUnit.SECONDS);
                String response = (String) result.getPayload();
                Microservice healthStatus = objectMapper.readValue(response, Microservice.class);
                services.put(name, microservice);
            } catch (Exception e) {
                microservice.setActive(false);
                services.put(name, microservice);
            }

        }
        RegistrationListener.microserviceMap = services;
        System.out.println(services.toString());
    }
}
