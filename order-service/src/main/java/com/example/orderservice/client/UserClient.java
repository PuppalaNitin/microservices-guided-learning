package com.example.orderservice.client;

import com.example.orderservice.dto.ApiResponse;
import com.example.orderservice.dto.UserResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class UserClient {

	private final RestClient restClient;

	// DAY 8: Inject the configured RestClient bean from AppConfig
	public UserClient(RestClient userRestClient) {
		this.restClient = userRestClient;
	}

	@CircuitBreaker(name = "userService", fallbackMethod = "fallbackUser")
	@Retry(name = "userServiceRetry")
	public UserResponse getUser(Long id) {
		ApiResponse<UserResponse> apiResponse = restClient.get().uri("/api/users/{id}", id).retrieve()
				.onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
					throw new RuntimeException("User not found. Status: " + response.getStatusCode());
				}).onStatus(HttpStatusCode::is5xxServerError, (request, response) -> {
					throw new RuntimeException("User service error. Status: " + response.getStatusCode());
				}).body(new ParameterizedTypeReference<ApiResponse<UserResponse>>() {
				});

		if (apiResponse != null && apiResponse.isSuccess() && apiResponse.getData() != null) {
			return apiResponse.getData();
		}
		throw new RuntimeException("User service returned empty or unsuccessful response");
	}

	// DAY 8: Fallback — same return type, same params + Throwable
	private UserResponse fallbackUser(Long id, Throwable throwable) {
		System.out.println(">>> FALLBACK TRIGGERED for userId=" + id + " | Reason: " + throwable.getMessage());
		return new UserResponse();
	}
}