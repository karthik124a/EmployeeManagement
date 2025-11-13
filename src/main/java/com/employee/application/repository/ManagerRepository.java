package com.employee.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.application.model.Manager;

public interface ManagerRepository extends JpaRepository<Manager, Long> {

}
