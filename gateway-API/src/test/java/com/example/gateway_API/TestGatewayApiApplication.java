package com.example.gateway_API;

import com.example.gatewayAPI.GatewayApiApplication;
import org.springframework.boot.SpringApplication;

public class TestGatewayApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(GatewayApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
