package com.luaforge.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.luaforge.model.Account;

@Controller
public class HomeController {
	
	@GetMapping("/")
	public String index() {
		return "index";
	}
	
	@GetMapping("/login")
	public String login(Model model) {
		model.addAttribute("acc", new Account());
		return "login";
	}
	
	@PostMapping("/login")
	public String login(Model model, Account acc) {
		return "login";
	}
}
