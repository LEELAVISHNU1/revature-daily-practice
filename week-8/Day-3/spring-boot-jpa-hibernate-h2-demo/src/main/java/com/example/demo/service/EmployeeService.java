package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {
	private EmployeeRepository employeeRepository;
	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository=employeeRepository;
	}
	
	public List<Employee> getAllEmployees(){
		return employeeRepository.findAll();
	}
	
	public Employee addEmployee(Employee emp) {
		System.out.println(emp.getId()+" - "+emp.getName()+" - "+emp.getSalary());
		return employeeRepository.save(emp);
	}
	
	public Employee getEmployeeById(int id) {
		return employeeRepository.findById(id)
				.orElseThrow(()->new RuntimeException("Employee not found with id : "+id));
	}
	
	public Employee updateEmployee(int id,Employee updatedEmployee) {
		Employee existingEmployee=employeeRepository.findById(id)
				.orElseThrow(()->new RuntimeException("Employee not found with id : "+id));
		
		existingEmployee.setName(updatedEmployee.getName());
		existingEmployee.setSalary(updatedEmployee.getSalary());
		
		return employeeRepository.save(existingEmployee);
	}
	
	public void deleteEmployee(int id) {
		Employee existing=employeeRepository.findById(id)
				.orElseThrow(()->new RuntimeException("Employee not found with id :"+id));
		employeeRepository.delete(existing);
	}
	
}
