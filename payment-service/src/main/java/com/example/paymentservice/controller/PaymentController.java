package com.example.paymentservice.controller;

import com.example.paymentservice.dto.ApiResponse;
import com.example.paymentservice.dto.PaymentRequest;
import com.example.paymentservice.dto.PaymentResponse;
import com.example.paymentservice.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

	private final PaymentService paymentService;
	private int tempFailCount = 0;

	public PaymentController(PaymentService paymentService) {
		this.paymentService = paymentService;
	}

	// ==================== YOUR EXISTING ENDPOINTS (UNCHANGED) ====================

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<PaymentResponse>> getPayment(@PathVariable Long id) {
		PaymentResponse payment = paymentService.getPaymentById(id);
		if (payment != null) {
			return ResponseEntity.ok(ApiResponse.success("Payment found", payment));
		}
		return ResponseEntity.status(404).body(ApiResponse.error("Payment with ID " + id + " not found"));
	}

	@GetMapping("/order/{orderId}")
	public ResponseEntity<ApiResponse<PaymentResponse>> getPaymentByOrder(@PathVariable Long orderId) {
		PaymentResponse payment = paymentService.getPaymentByOrderId(orderId);
		if (payment != null) {
			return ResponseEntity.ok(ApiResponse.success("Payment found for order", payment));
		}
		return ResponseEntity.status(404).body(ApiResponse.error("Payment for order " + orderId + " not found"));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<PaymentResponse>> createPayment(@RequestBody PaymentRequest request) {
		PaymentResponse payment = paymentService.processPayment(request);
		return ResponseEntity.status(201).body(ApiResponse.success("Payment processed successfully", payment));
	}

	// ==================== DAY 4: RESILIENCE TEST ENDPOINTS ====================

	/**
	 * Day 4 Test: Intentionally SLOW endpoint (10 seconds) Order Service timeout (3
	 * sec) will trigger before this finishes
	 */
	@PostMapping("/slow")
	public ResponseEntity<ApiResponse<PaymentResponse>> slowPayment(@RequestBody PaymentRequest request)
			throws InterruptedException {
		System.out.println("🐌 Payment Service: Sleeping for 10 seconds...");
		Thread.sleep(10000);
		PaymentResponse payment = paymentService.processPayment(request);
		return ResponseEntity.ok(ApiResponse.success("Payment processed after delay", payment));
	}

	/**
	 * Day 4 Test: Temporary failure (fails first 2 times, then succeeds) Triggers
	 * Retry pattern in Order Service
	 */
	@PostMapping("/temp-fail")
	public ResponseEntity<ApiResponse<PaymentResponse>> tempFailingPayment(@RequestBody PaymentRequest request) {
		tempFailCount++;
		System.out.println("💥 Payment Service: Temporary fail attempt #" + tempFailCount);

		if (tempFailCount <= 2) {
			throw new RuntimeException("Simulated temporary failure");
		}

		tempFailCount = 0;
		System.out.println("✅ Payment Service: Success on attempt #3");
		PaymentResponse payment = paymentService.processPayment(request);
		return ResponseEntity.ok(ApiResponse.success("Payment succeeded on retryable attempt", payment));
	}

	/**
	 * Day 4 Test: Always fails (for Circuit Breaker testing) After 5 failures,
	 * Order Service circuit OPENS
	 */
	@PostMapping("/fail")
	public ResponseEntity<ApiResponse<PaymentResponse>> alwaysFailingPayment(@RequestBody PaymentRequest request) {
		System.out.println("💥 Payment Service: Always failing intentionally!");
		throw new RuntimeException("Payment Service is completely down!");
	}
}