package com.AzureSample.model;

public class EmployeeResponse {

    private Long id;
    private String name;
    private String department;
    private Double salary;

    public EmployeeResponse(Long id, String name, String department, Double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public Double getSalary() {
        return salary;
    }
}
