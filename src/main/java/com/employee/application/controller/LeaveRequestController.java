package com.employee.application.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.employee.application.model.*;
import com.employee.application.repository.*;

@RestController
@RequestMapping("/api/leaves")
public class LeaveRequestController {
	LeaveRequestRepository leaveRepo;
	EmployeeRepository empRepo;
	ManagerRepository mgrRepo;
	
	public LeaveRequestController(LeaveRequestRepository leaveRepo, EmployeeRepository empRepo, ManagerRepository mgrRepo) {
		this.leaveRepo = leaveRepo;
		this.empRepo = empRepo;
		this.mgrRepo = mgrRepo;
	}
	
	@PostMapping("/apply")
	public ResponseEntity<?> apply(@RequestBody LeaveRequestDTO req){
		Employee emp = empRepo.findById(req.employeeId)
				.orElseThrow(() -> new RuntimeException("Employee not found"));
		
		Manager mgr = mgrRepo.findById(req.managerId)
				.orElseThrow(() -> new RuntimeException("Manager not found"));
		
		LeaveRequest leave = new LeaveRequest(emp, mgr, req.startDate, req.endDate, req.reason);
		return ResponseEntity.ok(leaveRepo.save(leave));
	}
	
	@GetMapping("/manager/{managerId}")
	public List<LeaveRequest> getLeavesForManager(@PathVariable Long managerId){
		return leaveRepo.findByManagerId(managerId);
	}
	
	@GetMapping("/employee/{employeeId}")
	public List<LeaveRequest> getLeavesForEmployee(@PathVariable Long employeeId){
		return leaveRepo.findByEmployeeId(employeeId);
	}
	
	@PutMapping("/{leaveId}/status")
	public ResponseEntity<?> updateStatus(@PathVariable Long leaveId, @RequestParam LeaveStatus status){
		LeaveRequest leave = leaveRepo.findById(leaveId)
				.orElseThrow(() -> new RuntimeException("Leave request not found"));
		leave.setStatus(status);
		return ResponseEntity.ok(leaveRepo.save(leave));
	}
	
}
