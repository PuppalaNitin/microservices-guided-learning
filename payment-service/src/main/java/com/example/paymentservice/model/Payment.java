package com.example.paymentservice.model;

public class Payment {
	private Long id; // or paymentId
	private Long orderId;
	private Double amount;
	private String status;
	private String paymentMethod;

	public Payment() {
	}

	public Payment(Long id, Long orderId, Double amount, String status, String paymentMethod) {
		this.id = id;
		this.orderId = orderId;
		this.amount = amount;
		this.status = status;
		this.paymentMethod = paymentMethod;
	}

	public Long getId() {
		return id;
	} // ✅ This is what PaymentService calls

	public void setId(Long id) {
		this.id = id;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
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

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
}