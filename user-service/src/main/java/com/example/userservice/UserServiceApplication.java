package com.example.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class UserServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(UserServiceApplication.class, args);
		System.out.println("========================================");
		System.out.println("  USER SERVICE STARTED ON PORT 8085   ");
		System.out.println("  Registered with Eureka               ");
		System.out.println("========================================");
	}
}