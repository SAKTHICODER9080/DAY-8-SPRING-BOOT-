package com.sakthi.EmployeeAPI;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	@GetMapping("/hello")
  public String hello() {
	  return "Hello Seenu! Welcome to Spring Boot  He is a mad ";
  }
	@GetMapping
	public String welcome() {
		return"Welcome to Employee API";
	}
	
}
