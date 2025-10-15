package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Calculator {

	@RequestMapping("/")
	public String home() {
		return "home";
	}
	
	@RequestMapping("/addition")
	public String add() {
		return "addition";
	}
	
	@RequestMapping("/result")
	public String res(@RequestParam("n1") int a,@RequestParam("n2") int b) {
		
		System.out.println("No. 1 : "+a);
		System.out.println("No. 2 : "+b);
		System.out.println("sum : "+(a+b));
		return "result";
	}
	
	@RequestMapping("/home")
	public String h() {
		return "home";
	}
	
}
