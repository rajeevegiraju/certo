package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.navbar;
import com.example.demo.services.navbarservice;
@RestController 
@RequestMapping("/api/v1")
public class navbarcontroller {
	@Autowired
	navbarservice service;
	@PostMapping("/add")
	public String adddata(navbar n) {
		return service.adddata(n);
		
	}

}
