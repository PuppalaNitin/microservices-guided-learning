package com.example.orderservice.controller;

import com.example.orderservice.dto.ApiResponse;
import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.dto.OrderWithUserResponse;
import com.example.orderservice.dto.PaymentRequest;
import com.example.orderservice.dto.PaymentResponse;
import com.example.orderservice.model.Order;
import com.example.orderservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	// ==================== YOUR EXISTING ENDPOINTS (UNCHANGED) ====================

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<OrderResponse>> getOrderById(@PathVariable Long id) {
		OrderResponse order = orderService.getOrderWithUser(id);

		if (order == null) {
			return ResponseEntity.status(404).body(ApiResponse.error("Order with ID " + id + " does not exist"));
		}

		String status = order.getUserFetchStatus();

		if ("SUCCESS".equals(status)) {
			return ResponseEntity.ok(ApiResponse.success("Order retrieved with user details", order));
		} else if ("USER_NOT_FOUND".equals(status)) {
			return ResponseEntity.ok(ApiResponse.success("Order found but associated user does not exist", order));
		} else if ("USER_SERVICE_UNAVAILABLE".equals(status)) {
			return ResponseEntity.status(503)
					.body(ApiResponse.error("Order found but User Service is temporarily unavailable", order));
		} else {
			return ResponseEntity.ok(ApiResponse.success("Order found with partial user data", order));
		}
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<Order>>> getAllOrders() {
		List<Order> orders = orderService.getAllOrders();
		return ResponseEntity.ok(ApiResponse.success("Orders retrieved", orders));
	}

	// ==================== DAY 5: RestClient Communication ====================

	/**
	 * Day 5: Get Order with User details via NEW UserClient (RestClient) Gateway
	 * URL: GET http://localhost:8080/api/orders/101/with-user-day5
	 */
	@GetMapping("/{orderId}/with-user-day5")
	public ResponseEntity<ApiResponse<OrderWithUserResponse>> getOrderWithUserDay5(@PathVariable Long orderId) {
		OrderWithUserResponse response = orderService.getOrderWithUserDay5(orderId);
		return ResponseEntity.ok(ApiResponse.success("Order with user details via RestClient", response));
	}

	// ==================== DAY 4: Resilient Payment Endpoints ====================

	/**
	 * Day 4: Normal Payment (Circuit Breaker + Retry active) Gateway URL: POST
	 * http://localhost:8080/api/orders/5001/payment
	 */
	@PostMapping("/{orderId}/payment")
	public ResponseEntity<ApiResponse<PaymentResponse>> processPayment(@PathVariable Long orderId,
			@RequestBody PaymentRequest request) {
		PaymentResponse response = orderService.processPayment(orderId, request.getAmount());
		return ResponseEntity.ok(ApiResponse.success("Payment processed", response));
	}

	/**
	 * Day 4: TEST TIMEOUT — calls intentionally slow endpoint (10s sleep) Gateway
	 * URL: POST http://localhost:8080/api/orders/5001/payment/test-timeout
	 */
	@PostMapping("/{orderId}/payment/test-timeout")
	public ResponseEntity<ApiResponse<PaymentResponse>> testTimeout(@PathVariable Long orderId,
			@RequestBody PaymentRequest request) {
		PaymentResponse response = orderService.processPaymentTimeoutTest(orderId, request.getAmount());
		return ResponseEntity.ok(ApiResponse.success("Timeout test completed", response));
	}

	/**
	 * Day 4: TEST RETRY — calls endpoint that fails first 2 times, then succeeds
	 * Gateway URL: POST http://localhost:8080/api/orders/5001/payment/test-retry
	 */
	@PostMapping("/{orderId}/payment/test-retry")
	public ResponseEntity<ApiResponse<PaymentResponse>> testRetry(@PathVariable Long orderId,
			@RequestBody PaymentRequest request) {
		PaymentResponse response = orderService.processPaymentRetryTest(orderId, request.getAmount());
		return ResponseEntity.ok(ApiResponse.success("Retry test completed", response));
	}

	/**
	 * Day 4: TEST CIRCUIT BREAKER — calls endpoint that always fails Gateway URL:
	 * POST http://localhost:8080/api/orders/5001/payment/test-circuit
	 */
	@PostMapping("/{orderId}/payment/test-circuit")
	public ResponseEntity<ApiResponse<PaymentResponse>> testCircuitBreaker(@PathVariable Long orderId,
			@RequestBody PaymentRequest request) {
		PaymentResponse response = orderService.processPaymentCircuitTest(orderId, request.getAmount());
		return ResponseEntity.ok(ApiResponse.success("Circuit breaker test completed", response));
	}
}