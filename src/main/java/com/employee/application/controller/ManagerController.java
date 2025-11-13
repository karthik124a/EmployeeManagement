package com.employee.application.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.application.model.Manager;
import com.employee.application.repository.ManagerRepository;

@RestController
@RequestMapping("/api/managers")
public class ManagerController {
	ManagerRepository repo;
	public ManagerController(ManagerRepository repo) {
		this.repo = repo;
	}
	
	@PostMapping
	public ResponseEntity<Manager> create(@RequestBody Manager manager){
		return ResponseEntity.ok(repo.save(manager));
	}
	
	@GetMapping
	public List<Manager> getAll(){
		return repo.findAll();
	}
}
