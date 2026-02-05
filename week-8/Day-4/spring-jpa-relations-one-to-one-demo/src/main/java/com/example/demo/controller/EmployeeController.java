package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.EmployeeCreateRequest;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@GetMapping
	public List<Employee> all() {
		List<Employee> employees = employeeService.getAll();
		for (Employee employee : employees) {
			System.out.println(employee.getName() + "- " + employee.getEmail());
		}
		return employeeService.getAll();
	}

	@GetMapping("/{id}")
	public Employee byId(@PathVariable Long id) {
		return employeeService.getById(id);
	}

	@PostMapping("/create")
	public Employee create(@RequestBody EmployeeCreateRequest employeeProfile) {
		return employeeService.createEmployeeWithProfile(employeeProfile.getName(), employeeProfile.getEmail(),
				employeeProfile.getProfile().getPhone(), employeeProfile.getProfile().getAddress());

	}

	@PutMapping("/{id}")
	public Employee update(@PathVariable Long id, @RequestBody EmployeeCreateRequest req) {
		return employeeService.updateEmployeeWithProfile(id, req.getName(), req.getEmail(), req.getProfile().getPhone(),
				req.getProfile().getAddress());
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		employeeService.deleteById(id);
		return "Deleted employee id: "+id;
	}
}
