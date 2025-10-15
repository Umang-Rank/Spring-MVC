package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {
	
	@RequestMapping("/")
	public String login() {
		return "login";
	}

	@RequestMapping("/loginsuccess")
	public String loginSuccess(@RequestParam("username") String us,@RequestParam("password") String ps) {
		
		System.out.println("Username : "+us);
		System.out.println("Password : "+ps);
		
		if(us.equals("admin") && ps.equals("admin@1234")) {
			return "loginsuccess";
		}
		return "login";
	}
	
	@RequestMapping("/reg")
	public String regPage() {
	
		return "register";
	}
	
	@RequestMapping("/logout")
	public String logout() {
		return "login";
	}
}
