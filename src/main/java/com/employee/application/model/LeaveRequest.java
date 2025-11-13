package com.employee.application.model;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class LeaveRequest {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	@ManyToOne(optional=false)
	@JoinColumn(name = "employee_id")
	Employee employee;
	
	@ManyToOne(optional=false)
	@JoinColumn(name = "manager_id")
	Manager manager;
	
	LocalDate startDate;
	LocalDate endDate;
	String reason;
	
	@Enumerated(EnumType.STRING)
	LeaveStatus status = LeaveStatus.PENDING;
	
	public LeaveRequest() {}
	
	public LeaveRequest(Employee employee, Manager manager, LocalDate startDate, LocalDate endDate,
			String reason) {
		super();
		this.employee = employee;
		this.manager = manager;
		this.startDate = startDate;
		this.endDate = endDate;
		this.reason = reason;
	}
	public LeaveRequest(Long id, Employee employee, Manager manager, LocalDate startDate, LocalDate endDate,
			String reason, LeaveStatus status) {
		super();
		this.id = id;
		this.employee = employee;
		this.manager = manager;
		this.startDate = startDate;
		this.endDate = endDate;
		this.reason = reason;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public Manager getManager() {
		return manager;
	}

	public void setManager(Manager manager) {
		this.manager = manager;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public LeaveStatus getStatus() {
		return status;
	}

	public void setStatus(LeaveStatus status) {
		this.status = status;
	}
	
	
	
}
