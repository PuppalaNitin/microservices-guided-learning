package com.example.userservice.service;

import com.example.userservice.dto.UserResponse;
import com.example.userservice.model.User;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

	private static final Map<Long, User> users = new HashMap<>();

	static {
		users.put(1L, new User(1L, "Rahul Sharma", "rahul.sharma@enterprise.com", "+91-9876543210"));
		users.put(2L, new User(2L, "Priya Patel", "priya.patel@enterprise.com", "+91-9876543211"));
		users.put(3L, new User(3L, "Amit Kumar", "amit.kumar@enterprise.com", "+91-9876543212"));
		users.put(4L, new User(4L, "Sneha Gupta", "sneha.gupta@enterprise.com", "+91-9876543213"));
	}

	/**
	 * Day 2 Change: Returns UserResponse (DTO) instead of internal User model
	 */
	public UserResponse getUserById(Long id) {
		User user = users.get(id);
		if (user != null) {
			return mapToResponse(user);
		}
		return null; // Controller handles null → 404
	}

	public List<UserResponse> getAllUsers() {
		List<UserResponse> result = new ArrayList<>();
		for (User user : users.values()) {
			result.add(mapToResponse(user));
		}
		return result;
	}

	/**
	 * Day 2 Addition: The BOUNDARY between internal model and external API
	 * 
	 * We deliberately choose which fields to expose. If the internal User model
	 * changes (add fields, rename columns), this method protects the API contract
	 * from breaking.
	 */
	private UserResponse mapToResponse(User user) {
		return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getPhone()
		// Intentionally NOT including: password, isDeleted, createdAt, internalNotes
		);
	}
}