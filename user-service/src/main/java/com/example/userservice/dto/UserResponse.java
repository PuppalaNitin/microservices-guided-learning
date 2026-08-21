package com.example.userservice.dto;

public class UserResponse {
	private Long userId;
	private String fullName;
	private String emailAddress;
	private String contactNumber;

	public UserResponse() {
	}

	public UserResponse(Long userId, String fullName, String emailAddress, String contactNumber) {
		this.userId = userId;
		this.fullName = fullName;
		this.emailAddress = emailAddress;
		this.contactNumber = contactNumber;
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