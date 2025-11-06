package com.example.gatewayAPI.model;

import lombok.*;
import org.springframework.stereotype.Component;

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
