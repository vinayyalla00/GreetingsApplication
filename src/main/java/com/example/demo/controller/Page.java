package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.service.GreetingService;

@Controller
public class Page {
	
	@Autowired
	GreetingService greetingService;
	@GetMapping("/")
	String welcome() {
		
		
		return "welcome";
		
	}	
		@RequestMapping("/submitName")
	public String submitName(@RequestParam("userName") String userName , Model m) { 
			
			String greetings = greetingService.greet(userName);
			
			m.addAttribute("message", greetings);
			
			return "greeting";
			
		
	}

}
