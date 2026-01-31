package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.demo.model.Department;
import com.demo.model.Employee;
import com.demo.service.DepartmentService;
import com.demo.service.EmployeeService;


@Controller //it will take web request the its acts as a controller class
public class EmployeeController {
	
	
	private EmployeeService service; //injecting service field
	private DepartmentService deptService;
	
	
	@Autowired //wiring service object with controller
	public EmployeeController(EmployeeService service, DepartmentService deptService) {
		
		this.service = service;
		this.deptService = deptService;
	}
	
	//handler method to handle list of employee
	@GetMapping("/employees")
	public String listEmployees(Model model) {
		
		model.addAttribute("employees", service.getAllEmployees());
		return "employees";//jsp page
	}
	
	
	//creating an empty form
	@GetMapping("/employees/new")
	public String createEmployeeForm(Model model) {
		Employee employee = new Employee();
		model.addAttribute("employee", employee);
		model.addAttribute("departments", deptService.getAllDepartments());
		return "create_employee";//jsp page
	}
	
	//save employee data
	@PostMapping("/employees")
	public String saveEmployee(@ModelAttribute("employee") Employee employee, @RequestParam("deptId") Long deptId) {
		
		Department dept = deptService.getDepartmentById(deptId);
		employee.setDept(dept);
		
		service.saveEmployee(employee);
		return "redirect:/employees";
	}
	
	
	@GetMapping("/employees/edit/{id}")
	public String editEmployeeForm(@PathVariable Long id, Model model) {
		
		model.addAttribute("employee", service.getEmployeeById(id));
		model.addAttribute("departments", deptService.getAllDepartments());
		return "edit_employee"; //jsp file
	}
	
	//updating and store form of employee
	
	@PostMapping("/employees/{id}")
	public String updateEmployeeForm(@ModelAttribute("employee") Employee employee,
			@PathVariable Long id,
			@RequestParam("deptId") Long deptId, Model model) {
		
		Employee existEmp = service.getEmployeeById(id);
		
		existEmp.setId(id);
		existEmp.setFirstName(employee.getFirstName());
		existEmp.setLastName(employee.getLastName());
		existEmp.setEmail(employee.getEmail());
		
		Department dept = deptService.getDepartmentById(deptId);
		existEmp.setDept(dept);
		
		service.updateEmployee(existEmp);
		return "redirect:/employees";
	}
	
	
	//delete Employee
	@GetMapping("/employees/delete/{id}")
	public String deleteEmployee(@PathVariable Long id) {
		
		service.deleteEmployee(id);
		return "redirect:/employees";
	}
	
	
	
	
}
