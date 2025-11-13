package com.employee.application.model;

import java.time.LocalDate;

public class LeaveRequestDTO {
	public Long employeeId;
	public Long managerId;
	public LocalDate startDate;
	public LocalDate endDate;
	public String reason;
	
}
