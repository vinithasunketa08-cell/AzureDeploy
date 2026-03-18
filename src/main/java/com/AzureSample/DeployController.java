package com.AzureSample;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeployController {

	@GetMapping("/test-url")
	public String testAPI() {
		return "Test API is working";
	}

	@GetMapping("/public/test-url")
    public String testPublicUrl()
	{
		return "Test ublic  URL is working";
	}
}
