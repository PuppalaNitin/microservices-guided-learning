package com.example.userservice.dto;

import java.time.LocalDateTime;

/**
 * Standard API Response Wrapper
 * 
 * Day 2 Addition: Every endpoint returns this structure so consumers always
 * know what to expect.
 * 
 * Structure: success: true/false message: human-readable description data: the
 * actual payload (can be null) timestamp: when the response was generated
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

	// Factory methods for clean, readable code
	public static <T> ApiResponse<T> success(T data) {
		return new ApiResponse<>(true, "Success", data);
	}

	public static <T> ApiResponse<T> success(String message, T data) {
		return new ApiResponse<>(true, message, data);
	}

	public static <T> ApiResponse<T> error(String message) {
		return new ApiResponse<>(false, message, null);
	}

	// Getters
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