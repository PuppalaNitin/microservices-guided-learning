package com.example.userservice.model;

import java.time.LocalDateTime;

/**
 * INTERNAL MODEL - Never exposed directly via API
 * 
 * Day 2 Addition: Added sensitive/internal fields to demonstrate why DTOs are
 * critical. These fields must NEVER reach consumers.
 */
public class User {
	private Long id;
	private String name;
	private String email;
	private String phone;

	// NEW FIELDS for Day 2 - Internal only!
	private String password; // Sensitive!
	private boolean isDeleted; // Internal flag!
	private LocalDateTime createdAt; // Audit field!
	private String internalNotes; // Admin notes!

	public User() {
	}

	public User(Long id, String name, String email, String phone) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.password = "hidden";
		this.isDeleted = false;
		this.createdAt = LocalDateTime.now();
		this.internalNotes = "Internal use only";
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isDeleted() {
		return isDeleted;
	}

	public void setDeleted(boolean deleted) {
		isDeleted = deleted;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public String getInternalNotes() {
		return internalNotes;
	}

	public void setInternalNotes(String internalNotes) {
		this.internalNotes = internalNotes;
	}
}