package com.luaforge.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	@GetMapping("/")
	public String index() {
		return "index";
	}
	
	@GetMapping("/luadata")
	public String luadata() {
		return "luadata";
	}
	
	@GetMapping("/luaquest")
	public String luaquest() {
		return "luaquest";
	}
	
	@GetMapping("/luamarket")
	public String luamarket() {
		return "luamarket";
	}
}
