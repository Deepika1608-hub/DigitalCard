package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
public class ValentineWebsiteApplication {
	
	@GetMapping("/")
	public String home() {
		return "index";
	}
	
	@GetMapping("/love")
	public String lovePage() {
		return "love";
	}
	
	@GetMapping("/hidden-text")
	public String getHiddenText() {
		return "love";
	}
	

	
	public static void main(String args[]) {
		SpringApplication.run(ValentineWebsiteApplication.class, args);
	}
}


