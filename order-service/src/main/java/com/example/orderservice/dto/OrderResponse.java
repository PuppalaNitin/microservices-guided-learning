package com.example.orderservice.dto;

/**
 * OrderResponse DTO - Day 2 Improved
 * 
 * The intentional API contract for order data.
 * 
 * Day 2 Changes: - Renamed from OrderResponseDto to OrderResponse - Added
 * userFetchStatus to tell consumers what happened with user fetch - userInfo
 * type changed from UserDto to UserInfo
 */
public class OrderResponse {
	private Long orderId;
	private String productName;
	private Double amount;
	private String orderStatus;
	private UserInfo userInfo;
	private String userFetchStatus; // SUCCESS, USER_NOT_FOUND, USER_SERVICE_UNAVAILABLE, ERROR

	public OrderResponse() {
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public UserInfo getUserInfo() {
		return userInfo;
	}

	public void setUserInfo(UserInfo userInfo) {
		this.userInfo = userInfo;
	}

	public String getUserFetchStatus() {
		return userFetchStatus;
	}

	public void setUserFetchStatus(String userFetchStatus) {
		this.userFetchStatus = userFetchStatus;
	}
}