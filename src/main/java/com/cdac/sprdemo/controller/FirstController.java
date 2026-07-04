package com.cdac.sprdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class FirstController {
	
	@GetMapping("/hello")
	public String hello() {
		return "Welcome to SpringBoot Demo for Devops";
	}

	@GetMapping("/greet/{name}")
	public String greet(@PathVariable String name) {
		return "Hello " + name;
	}
}
