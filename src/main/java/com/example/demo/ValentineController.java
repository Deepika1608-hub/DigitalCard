package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class ValentineController {
	
	@GetMapping("/")
	public String home() {
		return "index";
	}
	
	@GetMapping("/love")
		public String love() {
			return "love";
		}
	
	
	@GetMapping("/surprise")
	public String surprise() {
		return "surprise";
	}
	
	@GetMapping("/proposal")
	public String proposal() {
		return "proposal";
	}
	
}
