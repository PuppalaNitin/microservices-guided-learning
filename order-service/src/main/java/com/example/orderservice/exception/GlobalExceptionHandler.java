package com.example.orderservice.exception;

import com.example.orderservice.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.ResourceAccessException;

@ControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * Catches connection errors when User Service (or any downstream) is down
	 */
	@ExceptionHandler(ResourceAccessException.class)
	public ResponseEntity<ApiResponse<Object>> handleConnectionError(ResourceAccessException ex) {
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE) // 503
				.body(ApiResponse.error("User service is unavailable. Please try again later."));
	}

	/**
	 * Catches RuntimeExceptions thrown by UserClient (e.g., 404, 500 from onStatus)
	 */
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiResponse<Object>> handleRuntimeError(RuntimeException ex) {
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE) // 503
				.body(ApiResponse.error(ex.getMessage()));
	}

	/**
	 * Safety net for any other unexpected errors
	 */
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Object>> handleAllErrors(Exception ex) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR) // 500
				.body(ApiResponse.error("Unexpected error: " + ex.getMessage()));
	}
}