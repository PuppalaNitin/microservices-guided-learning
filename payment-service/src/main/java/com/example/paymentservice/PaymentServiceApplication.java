package com.example.paymentservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class PaymentServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(PaymentServiceApplication.class, args);
		System.out.println("========================================");
		System.out.println("  PAYMENT SERVICE STARTED ON PORT 8083");
		System.out.println("  Registered with Eureka               ");
		System.out.println("========================================");
	}
}