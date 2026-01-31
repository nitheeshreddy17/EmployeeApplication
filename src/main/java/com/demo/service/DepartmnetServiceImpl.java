package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.DepartmentDao;
import com.demo.model.Department;

@Service
public class DepartmnetServiceImpl implements DepartmentService{
	
	
	private DepartmentDao deptDao;
	
	@Autowired
	public DepartmnetServiceImpl(DepartmentDao deptDao) {
		super();
		this.deptDao = deptDao;
	}

	@Override
	public Department saveDepartment(Department dept) {
		// TODO Auto-generated method stub
		return deptDao.save(dept);
	}

	@Override
	public Department getDepartmentById(Long id) {
		// TODO Auto-generated method stub
		return deptDao.findById(id).orElse(null);
	}

	@Override
	public Department updateDepartmentById(Department department) {
		// TODO Auto-generated method stub
		return deptDao.save(department);
	}

	@Override
	public void deleteDepartmentById(Long id) {
		// TODO Auto-generated method stub
		deptDao.deleteById(id);
		
	}

	@Override
	public List<Department> getAllDepartments() {
		// TODO Auto-generated method stub
		return deptDao.findAll();
	}

}
