package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.EmployeeDao;
import com.demo.model.Employee;

//from dao layer to data enter into service layer

@Service //=@Component
public class EmployeeServiceImpl implements EmployeeService {
	
	//constructor injection
	private EmployeeDao empdao;
	
	@Autowired //dao layer is wired with service layer now
	public EmployeeServiceImpl(EmployeeDao empdao) {
		this.empdao=empdao;
		
	}

	@Override
	public Employee saveEmployee(Employee emp) {
		
		return empdao.save(emp);
	}

	@Override
	public Employee updateEmployee(Employee emp) {
		// TODO Auto-generated method stub
		return empdao.save(emp);
	}

	@Override
	public Employee getEmployeeById(Long id) {
		// TODO Auto-generated method stub
		return empdao.findById(id).get();
	}

	@Override
	public void deleteEmployee(Long id) {
		// TODO Auto-generated method stub
		empdao.deleteById(id);
		
	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return empdao.findAll();
	}

}
