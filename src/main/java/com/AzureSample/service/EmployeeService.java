package com.AzureSample.service;

import java.util.List;

import com.AzureSample.model.EmployeeRequest;
import com.AzureSample.model.EmployeeResponse;

public interface EmployeeService {

	EmployeeResponse createEmployee(EmployeeRequest request);

	List<EmployeeResponse> getAllEmployees();

}
