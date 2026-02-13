package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RevealController {
	
	@GetMapping("/hidden-text")
	public String getHiddenText() {
		return "This website exists only for you My Love";
	}

}
