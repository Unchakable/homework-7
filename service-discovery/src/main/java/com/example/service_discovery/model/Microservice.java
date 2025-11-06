package com.example.service_discovery.model;

import lombok.*;
import org.springframework.stereotype.Service;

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
