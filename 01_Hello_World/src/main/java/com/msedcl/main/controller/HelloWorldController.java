package com.msedcl.main.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class HelloWorldController {

	public HelloWorldController() {
		log.info("HelloWorldController object created");
		
	}
	
	@GetMapping("/")
	public String showWelcomePage() {
		log.info("showWelcomePage called");
		return "greet";
	}
	
	@GetMapping("next")
	public String showNext() {
		return "second";
	}
}
