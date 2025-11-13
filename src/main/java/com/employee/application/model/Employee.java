package com.employee.application.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity

public class Employee {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Long id;
	
	@Column(nullable=false)
	String name;
	
	@Column(unique=true, nullable=false)
	String email;
	
	@ManyToOne
	@JoinColumn(name="manager_id")
	@JsonBackReference("managerRef")
	Manager manager;
	
	public Employee() {}
	public Employee(Long id, String name, String email, Manager manager) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.manager = manager;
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

	public Manager getManager() {
		return manager;
	}

	public void setManager(Manager manager) {
		this.manager = manager;
	}
	
	
}
