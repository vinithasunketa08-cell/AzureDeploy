package com.AzureSample.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.AzureSample.model.EmployeeRequest;
import com.AzureSample.model.EmployeeResponse;
import com.AzureSample.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	private final EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}

	@PostMapping
	   @PreAuthorize("hasAuthority('SCOPE_create:client_grants')")
	public EmployeeResponse create(@RequestBody EmployeeRequest request) {
		return service.createEmployee(request);
	} 

	@GetMapping
	   @PreAuthorize("hasAnyAuthority('SCOPE_create:client_grants','SCOPE_read:client_grants','SCOPE_read:employees')")
	public List<EmployeeResponse> getAll() {
		return service.getAllEmployees();
	}
}