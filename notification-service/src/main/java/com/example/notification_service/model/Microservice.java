package com.example.notification_service.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Microservice {
    String name;
    String topic;
    boolean active;
}
