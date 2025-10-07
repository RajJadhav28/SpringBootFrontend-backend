package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.pojos.EmployeePojo;

@Controller//-->for MVC
//@RestController //-->for API
public class MyController {
	
	String name="Raj";
	
	
	@GetMapping("/")
//	@RequestMapping("/")
	public String index(Model model) {
		model.addAttribute("uname", name);
		return "home";
	}
	
	@GetMapping("/aboutus")
//	@RequestMapping("/second")
	public String aboutus() {
		return "aboutus";
	}
	
	
	
}
