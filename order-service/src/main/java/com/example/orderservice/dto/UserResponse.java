package com.example.orderservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserResponse {

	@JsonProperty("userId")
	private Long id;

	@JsonProperty("fullName")
	private String name;

	@JsonProperty("emailAddress")
	private String email;

	// No-arg constructor (required for Jackson deserialization)
	public UserResponse() {
	}

	// Getters
	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	// Setters (required for Jackson deserialization)
	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}