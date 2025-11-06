package com.example.userServise;

import org.springframework.boot.SpringApplication;

public class TestUserServiseApplication {

	public static void main(String[] args) {
		SpringApplication.from(UserServiseApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
