package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {
	
	
public	String greet(String userName) {
		
		return "Hello " + userName + " Welcome to kodnest";
		
	}
 
}
