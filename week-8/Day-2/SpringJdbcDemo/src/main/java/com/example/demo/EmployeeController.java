package com.example.demo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	private final EmployeeDao employeeDao;
	
	public EmployeeController(EmployeeDao employeeDao) {
		this.employeeDao=employeeDao;
	}
	
	@GetMapping("/employees")
	public List<Employee> getAllEmployees(){
		return employeeDao.getAllEmployees();
	}
	
	@GetMapping("/employee/{id}")
	public Employee getEmployeeById(@PathVariable int id) {
		return employeeDao.getEmployeeById(id);
	}
	
	@PostMapping("/employee")
	public String addEmployee(@RequestBody Employee empl) {
		employeeDao.addEmployee(empl);
		return "Employee added successfully";
	}
}
