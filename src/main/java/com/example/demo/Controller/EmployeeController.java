package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Employeedto;
import com.example.demo.Service.EmployeeService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	@Autowired
	public EmployeeService service;

	@GetMapping("/get")
	public String name() {
		return "Naveen";
	}
	@GetMapping("/")
	public String session(HttpServletRequest request) {
		return request.getSession().getId();
	}
	@PostMapping("/get")
	public String get(@RequestBody String name) {
		return name;
	}
	
	@PostMapping("/register")
	public void save(@RequestBody Employeedto emp) {
		service.saveemp(emp);
		
	}
	@GetMapping("/details")
	public List<Employeedto> get(){
		return service.get();
		
	}
	@PostMapping("/login")
	public void login(@RequestBody Employeedto emp) {
		service.verify(emp);
	}
}
