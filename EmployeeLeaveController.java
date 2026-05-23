package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.EmployeeLeave;
import com.example.demo.service.EmployeeLeaveService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/leave")
public class EmployeeLeaveController {
	
	@Autowired
	private EmployeeLeaveService service;
	
	@GetMapping
	public List<EmployeeLeave> getAll(){
		return service.getAllLeaves();
		
	}
	@PostMapping
	public String add(@Valid @RequestBody EmployeeLeave leave) {
		
		return service.addLeave(leave);
		
	}
	@GetMapping("/{id}")
	public EmployeeLeave getById(@PathVariable int id) {
		return service.getLeaveById(id);
		
	}
	@PutMapping("/{id}")
	public EmployeeLeave update(@PathVariable int id,@Valid @RequestBody EmployeeLeave leave) {
		
		return service.updateLeave(id,leave);
	}
	@DeleteMapping("/{id}")
	public String delete(@PathVariable int id) {
		return service.deleteLeave(id);
	}
	@PatchMapping("/{id}")
	public EmployeeLeave patch(@PathVariable int id, @RequestBody EmployeeLeave leave) {
		return service.PatchLeave(id,leave);
		
	}

}
