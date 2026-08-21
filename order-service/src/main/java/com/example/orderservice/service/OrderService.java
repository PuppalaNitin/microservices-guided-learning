package com.example.orderservice.service;

import com.example.orderservice.client.UserClient;
import com.example.orderservice.dto.*;
import com.example.orderservice.model.Order;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class OrderService {

	private final RestTemplate restTemplate;

	@Value("${user.service.url}")
	private String userServiceUrl;

	@Autowired
	private UserClient userClient;

	private static final Map<Long, Order> orders = new HashMap<>();

	static {
		orders.put(101L, new Order(101L, 1L, "Dell Laptop", 75000.0, "DELIVERED"));
		orders.put(102L, new Order(102L, 2L, "iPhone 15 Pro", 125000.0, "SHIPPED"));
		orders.put(103L, new Order(103L, 1L, "Wireless Mouse", 1500.0, "PENDING"));
		orders.put(104L, new Order(104L, 99L, "Headphones", 2500.0, "PENDING"));
	}

	public OrderService(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

	// ==================== EXISTING METHOD (UNCHANGED) ====================
	public OrderResponse getOrderWithUser(Long orderId) {
		Order order = orders.get(orderId);

		if (order == null) {
			return null;
		}

		OrderResponse response = new OrderResponse();
		response.setOrderId(order.getOrderId());
		response.setProductName(order.getProductName());
		response.setAmount(order.getAmount());
		response.setOrderStatus(order.getStatus());

		try {
			String url = userServiceUrl + "/api/users/" + order.getUserId();
			System.out.println("[OrderService] Calling User Service: " + url);

			ResponseEntity<ApiResponse<UserInfo>> userResponse = restTemplate.exchange(url, HttpMethod.GET, null,
					new ParameterizedTypeReference<ApiResponse<UserInfo>>() {
					});

			if (userResponse.getStatusCode() == HttpStatus.OK && userResponse.getBody() != null) {
				ApiResponse<UserInfo> apiResponse = userResponse.getBody();

				if (apiResponse.isSuccess() && apiResponse.getData() != null) {
					response.setUserInfo(apiResponse.getData());
					response.setUserFetchStatus("SUCCESS");
					System.out.println(
							"[OrderService] ✓ User fetched successfully: " + apiResponse.getData().getUserId());
				} else {
					response.setUserInfo(null);
					response.setUserFetchStatus("USER_NOT_FOUND");
				}
			}

		} catch (HttpClientErrorException.NotFound e) {
			System.out.println("[OrderService] ⚠ User not found (404) for userId: " + order.getUserId());
			response.setUserInfo(null);
			response.setUserFetchStatus("USER_NOT_FOUND");

		} catch (ResourceAccessException e) {
			System.out.println("[OrderService] ✗ CRITICAL: User Service is UNAVAILABLE — " + e.getMessage());
			response.setUserInfo(null);
			response.setUserFetchStatus("USER_SERVICE_UNAVAILABLE");

		} catch (Exception e) {
			System.out.println(
					"[OrderService] ✗ Unexpected error: " + e.getClass().getSimpleName() + " — " + e.getMessage());
			response.setUserInfo(null);
			response.setUserFetchStatus("ERROR: " + e.getClass().getSimpleName());
		}

		return response;
	}

	// ==================== DAY 5: RestClient Method (FIXED) ====================
	public OrderWithUserResponse getOrderWithUserDay5(Long orderId) {
		Order order = orders.get(orderId);
		if (order == null) {
			throw new RuntimeException("Order not found: " + orderId);
		}

		UserResponse user = userClient.getUser(order.getUserId());

		OrderWithUserResponse response = new OrderWithUserResponse();
		response.setOrderId(orderId);
		response.setProduct(order.getProductName());
		response.setAmount(order.getAmount());
		response.setUser(user);
		response.setMessage("Order " + orderId + " (" + order.getProductName() + ") belongs to " + user.getName());
		return response;
	}

	// ==================== DAY 4: FIXED PAYMENT METHODS ====================

	/**
	 * ✅ FIX: Uses exchange() + ParameterizedTypeReference to read ApiResponse
	 * wrapper
	 */
	@CircuitBreaker(name = "paymentCircuit", fallbackMethod = "paymentFallback")
	@Retry(name = "paymentRetry")
	public PaymentResponse processPayment(Long orderId, Double amount) {
		String url = "http://PAYMENT-SERVICE/api/payments";
		PaymentRequest request = new PaymentRequest(orderId, amount);

		ResponseEntity<ApiResponse<PaymentResponse>> response = restTemplate.exchange(url, HttpMethod.POST,
				new HttpEntity<>(request), new ParameterizedTypeReference<ApiResponse<PaymentResponse>>() {
				});

		return extractPaymentData(response);
	}

	@CircuitBreaker(name = "paymentCircuit", fallbackMethod = "paymentFallback")
	public PaymentResponse processPaymentTimeoutTest(Long orderId, Double amount) {
		String url = "http://PAYMENT-SERVICE/api/payments/slow";
		PaymentRequest request = new PaymentRequest(orderId, amount);

		ResponseEntity<ApiResponse<PaymentResponse>> response = restTemplate.exchange(url, HttpMethod.POST,
				new HttpEntity<>(request), new ParameterizedTypeReference<ApiResponse<PaymentResponse>>() {
				});

		return extractPaymentData(response);
	}

	@CircuitBreaker(name = "paymentCircuit", fallbackMethod = "paymentFallback")
	@Retry(name = "paymentRetry")
	public PaymentResponse processPaymentRetryTest(Long orderId, Double amount) {
		String url = "http://PAYMENT-SERVICE/api/payments/temp-fail";
		PaymentRequest request = new PaymentRequest(orderId, amount);

		ResponseEntity<ApiResponse<PaymentResponse>> response = restTemplate.exchange(url, HttpMethod.POST,
				new HttpEntity<>(request), new ParameterizedTypeReference<ApiResponse<PaymentResponse>>() {
				});

		return extractPaymentData(response);
	}

	@CircuitBreaker(name = "paymentCircuit", fallbackMethod = "paymentFallback")
	public PaymentResponse processPaymentCircuitTest(Long orderId, Double amount) {
		String url = "http://PAYMENT-SERVICE/api/payments/fail";
		PaymentRequest request = new PaymentRequest(orderId, amount);

		ResponseEntity<ApiResponse<PaymentResponse>> response = restTemplate.exchange(url, HttpMethod.POST,
				new HttpEntity<>(request), new ParameterizedTypeReference<ApiResponse<PaymentResponse>>() {
				});

		return extractPaymentData(response);
	}

	/**
	 * Helper method to safely extract PaymentResponse from ApiResponse wrapper
	 */
	private PaymentResponse extractPaymentData(ResponseEntity<ApiResponse<PaymentResponse>> response) {
		if (response.getBody() != null && response.getBody().getData() != null) {
			return response.getBody().getData();
		}
		throw new RuntimeException("Invalid or empty payment response from Payment Service");
	}

	// ==================== DAY 4: FALLBACK METHOD ====================
	public PaymentResponse paymentFallback(Long orderId, Double amount, Exception ex) {
		System.err.println("🔌 FALLBACK triggered for order " + orderId + ": " + ex.getMessage());
		PaymentResponse fallback = new PaymentResponse();
		fallback.setPaymentId("FALLBACK-" + orderId);
		fallback.setStatus("PENDING");
		fallback.setMessage("Payment service unavailable. Order queued for manual processing.");
		return fallback;
	}

	// ==================== EXISTING METHOD (UNCHANGED) ====================
	public List<Order> getAllOrders() {
		return new ArrayList<>(orders.values());
	}
}