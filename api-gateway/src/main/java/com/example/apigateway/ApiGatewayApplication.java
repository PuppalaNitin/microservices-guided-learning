package com.example.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayApplication {
	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
		System.out.println("========================================");
		System.out.println("  API GATEWAY STARTED ON PORT 8080    ");
		System.out.println("  Routes:                              ");
		System.out.println("    /api/users/**    -> User Service   ");
		System.out.println("    /api/orders/**   -> Order Service  ");
		System.out.println("    /api/payments/** -> Payment Service");
		System.out.println("========================================");
	}
}