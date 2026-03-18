package com.AzureSample.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AzureSample.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}