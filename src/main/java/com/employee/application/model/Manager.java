package com.employee.application.model;

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
public class Manager {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Long id;
	
	@Column(nullable=false)
	String name;
	
	@Column(unique=true, nullable=false)
	String email;
	
	@OneToMany(mappedBy="manager", cascade=CascadeType.ALL)
	@JsonManagedReference("managerRef")
	List<Employee> employees;
	
	public Manager() {}
	public Manager(Long id, String name, String email, List<Employee> employees) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.employees = employees;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public List<Employee> getEmployees() {
		return employees;
	}
	public void setEmployees(List<Employee> employees) {
		this.employees = employees;
	}

	
}
