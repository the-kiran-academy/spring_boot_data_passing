package com.tka.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.sym.Name;
import com.tka.model.Employee;

@RestController
public class TestController {

	// localhost:8080/check-balance/12345/ram
	@GetMapping(value = "/check-balance/{accNumber}/{name}")
	public String test(@PathVariable int accNumber,@PathVariable String name) {

		System.out.println(accNumber);
		System.out.println(name);
		return "Test successful!";
	}

	// http://localhost:8080/deposite?accNumber=1122&amount=500
	@GetMapping("/deposite")
	public String welcome(@RequestParam int accNumber,@RequestParam (defaultValue = "500") int amount) {
		System.out.println(accNumber);
		System.out.println(amount);
		return "welcome!";
	}
	
	// http://localhost:8080/register
	
	@PostMapping(value = "/register")
	public Object registerEmployee(@RequestBody Employee employee) {
		System.out.println(employee);
		return employee;	
	}
	

}
