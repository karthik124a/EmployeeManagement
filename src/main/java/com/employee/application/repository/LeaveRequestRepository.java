package com.employee.application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.application.model.LeaveRequest;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
	List<LeaveRequest> findByManagerId(Long managerId);
	List<LeaveRequest> findByEmployeeId(Long employeeId);
}
