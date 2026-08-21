package com.example.orderservice.model;

public class Order {
	private Long orderId;
	private Long userId;
	private String productName;
	private Double amount;
	private String status;

	public Order() {
	}

	public Order(Long orderId, Long userId, String productName, Double amount, String status) {
		this.orderId = orderId;
		this.userId = userId;
		this.productName = productName;
		this.amount = amount;
		this.status = status;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
