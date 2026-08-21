package com.example.userservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/config")
public class ConfigTestController {

	@Value("${app.message:NOT FOUND}")
	private String message;

	@Value("${app.timeout:NOT FOUND}")
	private String timeout;

	@GetMapping("/test")
	public String testConfig() {
		return "Message: " + message + " | Timeout: " + timeout;
	}
}