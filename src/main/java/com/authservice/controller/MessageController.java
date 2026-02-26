package com.authservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/welcomes")
//api/v1/auth- giving base url, using v1 for version
public class MessageController {
   //http://localhost:9081/api/v1/auth/welcome
	//open url
	@GetMapping("/message")
	public String getWelcome() {
		return "welcome";
	}
	//http://localhost:9081/api/v1/auth/hello
	// open url
	@GetMapping("/hello")
	public String gethello() {
		return "gethello";
	}
}
