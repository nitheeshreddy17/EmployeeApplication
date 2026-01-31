package com.demo.service;



import java.util.List;

import com.demo.model.Department;

public interface DepartmentService {
	
	
	Department saveDepartment(Department department);
	
	Department getDepartmentById(Long id);
	
	Department updateDepartmentById(Department department);
	
	void deleteDepartmentById(Long id);
	
	List<Department> getAllDepartments();
	
}
