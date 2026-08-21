package com.example.paymentservice.service;

import com.example.paymentservice.dto.PaymentRequest;
import com.example.paymentservice.dto.PaymentResponse;
import com.example.paymentservice.model.Payment;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PaymentService {

	private static final Map<Long, Payment> payments = new ConcurrentHashMap<>();
	private static final AtomicLong idGenerator = new AtomicLong(3);

	static {
		payments.put(1L, new Payment(1L, 101L, 75000.0, "PAID", "CREDIT_CARD"));
		payments.put(2L, new Payment(2L, 102L, 125000.0, "PAID", "UPI"));
		payments.put(3L, new Payment(3L, 103L, 1500.0, "PENDING", "CASH"));
	}

	public PaymentResponse getPaymentById(Long id) {
		Payment p = payments.get(id);
		return p != null ? mapToResponse(p) : null;
	}

	public PaymentResponse getPaymentByOrderId(Long orderId) {
		for (Payment p : payments.values()) {
			if (p.getOrderId().equals(orderId)) {
				return mapToResponse(p);
			}
		}
		return null;
	}

	public PaymentResponse processPayment(PaymentRequest request) {
		Long id = idGenerator.incrementAndGet();

		// Create and save payment
		Payment p = new Payment(id, request.getOrderId(), request.getAmount(), "SUCCESS", request.getPaymentMethod());
		payments.put(id, p);

		// Build response with proper String ID and message
		PaymentResponse response = new PaymentResponse();
		response.setPaymentId("PAY-" + id); // ✅ String format: PAY-4, PAY-5, etc.
		response.setStatus("SUCCESS"); // ✅ Proper status
		response.setMessage("Payment completed"); // ✅ Message field populated

		return response;
	}

	private PaymentResponse mapToResponse(Payment p) {
		PaymentResponse response = new PaymentResponse();
		response.setPaymentId("PAY-" + p.getId()); // Use getId() from Payment entity
		response.setStatus(p.getStatus());
		response.setMessage("Payment retrieved");
		return response;
	}
}