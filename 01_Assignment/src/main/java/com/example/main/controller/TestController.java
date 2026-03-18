package com.example.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class TestController {

	@GetMapping("/firstPage")
	public String firstPage() {
		log.info("First Page");
		
		return "One";
	}
	
	
	@GetMapping("Next")
	public static String showNext() {
		log.info("Second Page");
		return "two";
	}
	

	@GetMapping("previous")
	public static String showThirdPage() {
		return "three";
	}
	
}
