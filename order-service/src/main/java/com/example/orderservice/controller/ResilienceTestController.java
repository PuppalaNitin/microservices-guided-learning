package com.example.orderservice.controller;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/resilience")
public class ResilienceTestController {

	private final CircuitBreakerRegistry circuitBreakerRegistry;

	public ResilienceTestController(CircuitBreakerRegistry circuitBreakerRegistry) {
		this.circuitBreakerRegistry = circuitBreakerRegistry;
	}

	@GetMapping("/circuit-state")
	public Map<String, Object> getCircuitState() {
		Map<String, Object> result = new HashMap<>();
		CircuitBreaker cb = circuitBreakerRegistry.circuitBreaker("userService");

		result.put("circuitName", cb.getName());
		result.put("state", cb.getState().toString());
		result.put("failureRate", cb.getMetrics().getFailureRate());
		result.put("numberOfFailedCalls", cb.getMetrics().getNumberOfFailedCalls());
		result.put("numberOfSuccessfulCalls", cb.getMetrics().getNumberOfSuccessfulCalls());
		result.put("numberOfNotPermittedCalls", cb.getMetrics().getNumberOfNotPermittedCalls());
		return result;
	}
}