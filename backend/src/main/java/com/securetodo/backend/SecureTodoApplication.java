package com.securetodo.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SecureTodoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecureTodoApplication.class, args);
		System.out.println(System.getProperty("app.name"));

	}

}
