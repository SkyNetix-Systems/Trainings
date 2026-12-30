package com.chaicode.hello_spring_boot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class HelloSpringBootApplication implements CommandLineRunner {
	@Autowired
	Map<String, NotificationService> notificationServiceMap = new HashMap<>();

	public static void main(String[] args) {
		SpringApplication.run(HelloSpringBootApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// notificationService.send("Stream is LIVE!");
		for (var notificationService : notificationServiceMap.entrySet()) {
			notificationService.getValue().send("LIVE on YouTube!");
		}
	}
}
