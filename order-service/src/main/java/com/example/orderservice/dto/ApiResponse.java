package com.example.orderservice.dto;

import java.time.LocalDateTime;

/**
 * Standard API Response Wrapper - Day 2 Addition Same structure as User Service
 * for consistency across the platform.
 */
public class ApiResponse<T> {
	private boolean success;
	private String message;
	private T data;
	private String timestamp;

	public ApiResponse(boolean success, String message, T data) {
		this.success = success;
		this.message = message;
		this.data = data;
		this.timestamp = LocalDateTime.now().toString();
	}

	public static <T> ApiResponse<T> success(T data) {
		return new ApiResponse<>(true, "Success", data);
	}

	public static <T> ApiResponse<T> success(String message, T data) {
		return new ApiResponse<>(true, message, data);
	}

	public static <T> ApiResponse<T> error(String message) {
		return new ApiResponse<>(false, message, null);
	}

	public static <T> ApiResponse<T> error(String message, T data) {
		return new ApiResponse<>(false, message, data);
	}

	public boolean isSuccess() {
		return success;
	}

	public String getMessage() {
		return message;
	}

	public T getData() {
		return data;
	}

	public String getTimestamp() {
		return timestamp;
	}
}