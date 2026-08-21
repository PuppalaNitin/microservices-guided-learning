package com.example.orderservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Configuration
public class AppConfig {

	@Value("${user.service.connect-timeout-ms:2000}")
	private int connectTimeoutMs;

	@Value("${user.service.read-timeout-ms:3000}")
	private int readTimeoutMs;

	// ========== DAY 4: RestTemplate (keep for old payment calls) ==========
	@Bean
	@LoadBalanced
	public RestTemplate restTemplate(RestTemplateBuilder builder) {
		return builder.setConnectTimeout(Duration.ofMillis(connectTimeoutMs))
				.setReadTimeout(Duration.ofMillis(readTimeoutMs)).build();
	}

	// ========== DAY 8: @LoadBalanced RestClient.Builder ==========
	@Bean
	@LoadBalanced
	public RestClient.Builder restClientBuilder() {
		return RestClient.builder();
	}

	// ========== DAY 8: RestClient with timeouts + Eureka ==========
	@Bean
	public RestClient userRestClient(@LoadBalanced RestClient.Builder builder,
			@Value("${user.service.base-url}") String baseUrl) {
		SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
		factory.setConnectTimeout(connectTimeoutMs);
		factory.setReadTimeout(readTimeoutMs);
		return builder.baseUrl(baseUrl).requestFactory(factory).build();
	}
}