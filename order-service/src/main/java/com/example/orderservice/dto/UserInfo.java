package com.example.orderservice.dto;

/**
 * UserInfo DTO - Day 2 Renamed from UserDto
 * 
 * This represents user data received FROM User Service. Field names match User
 * Service's UserResponse for automatic JSON mapping.
 */
public class UserInfo {
	private Long userId;
	private String fullName;
	private String emailAddress;
	private String contactNumber;

	public UserInfo() {
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
}