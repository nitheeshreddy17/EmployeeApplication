package com.demo.service;

import java.util.List;

import com.demo.model.Employee;


public interface EmployeeService {
	
	
	Employee saveEmployee(Employee emp);
	
	Employee updateEmployee(Employee emp);
	
	Employee getEmployeeById(Long id);
	
	void deleteEmployee(Long id);
	
	List<Employee> getAllEmployees();
	
	
	
}
