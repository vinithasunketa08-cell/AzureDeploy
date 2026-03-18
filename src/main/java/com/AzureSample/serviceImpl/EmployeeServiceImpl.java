package com.AzureSample.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AzureSample.entity.Employee;
import com.AzureSample.model.EmployeeRequest;
import com.AzureSample.model.EmployeeResponse;
import com.AzureSample.repository.EmployeeRepository;
import com.AzureSample.service.EmployeeService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository repository;

	public EmployeeResponse createEmployee(EmployeeRequest request) {

		Employee emp = new Employee();
		emp.setName(request.getName());
		emp.setDepartment(request.getDepartment());
		emp.setSalary(request.getSalary());

		Employee saved = repository.save(emp);

		return new EmployeeResponse(saved.getId(), saved.getName(), saved.getDepartment(), saved.getSalary());
	}

	public List<EmployeeResponse> getAllEmployees() {

		return repository.findAll().stream()
				.map(e -> new EmployeeResponse(e.getId(), e.getName(), e.getDepartment(), e.getSalary()))
				.collect(Collectors.toList());
	}

}
