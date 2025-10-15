package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Calculator {
	
	@RequestMapping("/")
	public String m1() {
		return "cal";
	}

	@RequestMapping("/add")
	public String m2() {
		return "addition";
	}
	
	@RequestMapping("/sub")
	public String sub() {
		return "subtraction";
	}
	
	@RequestMapping("/mult")
	public String mul() {
		return "multiplication";
	}
	
	@RequestMapping("/div")
	public String div() {
		return "division";
	}
	
	@RequestMapping("/result")
	public String res(@RequestParam("n1") int n1,@RequestParam("n2") int n2,@RequestParam("sign") String sgn) {
		System.out.println("Number 1 :"+n1);
		System.out.println("Number 2 :"+n2);
		
		if(sgn.equals("+")) {
			System.out.println("Addition : "+(n1+n2));
		}else if(sgn.equals("-")) {
			System.out.println("Subtraction : "+(n1-n2));
		}else if(sgn.equals("*")) {
			System.out.println("Multiplication : "+(n1*n2));
		}else if(sgn.equals("/")) {
			System.out.println("Division : "+(n1/n2));
		}
		return "result";
	}
}
