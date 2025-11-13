package com.employee.application.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.employee.application.model.Employee;
import com.employee.application.model.Manager;
import com.employee.application.repository.EmployeeRepository;
import com.employee.application.repository.ManagerRepository;


@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	EmployeeRepository emp;
	ManagerRepository mgr;
	public EmployeeController(EmployeeRepository emp, ManagerRepository mgr) {
		this.emp = emp;
		this.mgr = mgr;
	}
	
	@PostMapping
	public ResponseEntity<?> create(@RequestBody Employee employee){
		if(employee.getManager() != null) {
			Manager manager = mgr.findById(employee.getManager().getId())
					.orElseThrow(() -> new RuntimeException("Manager not found"));
			employee.setManager(manager);
		}
		return ResponseEntity.ok(emp.save(employee));
	}
	
	@GetMapping
	public List<Employee> getAll(){
		return emp.findAll();
	}
}
