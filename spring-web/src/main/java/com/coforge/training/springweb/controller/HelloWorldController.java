package com.coforge.training.springweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
* Author  :Vishal.1.Chauhan
* Date    :Jul 30, 2025
* Time    :2:44:18 PM
* Project :spring-web
*/

@Controller
public class HelloWorldController {
	
	@GetMapping("/vishal")
	public String sayHllo() {
		return "hello"; // returns view to FC -- response to client
	}
	
	@GetMapping("/noida")
	public String getCoforge() {
		return "coforge";
	}
	
}
