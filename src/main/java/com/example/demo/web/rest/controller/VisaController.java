package com.example.demo.web.rest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class VisaController{

@GetMapping({"/", "/home","/find"})
	public String fetchAll() {
		return "Code is up and running....";
	}

}
